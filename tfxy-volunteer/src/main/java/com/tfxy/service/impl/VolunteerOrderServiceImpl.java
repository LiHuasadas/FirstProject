package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.context.BaseContext;
import com.tfxy.entity.VolunteerOrder;
import com.tfxy.enums.OrderStatus;
import com.tfxy.mapper.VolunteerOrderMapper;
import com.tfxy.result.Result;
import com.tfxy.service.IGeneralVolunteerService;
import com.tfxy.service.ISeckillVolunteerService;
import com.tfxy.service.IVolunteerOrderService;
import com.tfxy.util.RedisIdWorker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.connection.stream.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class VolunteerOrderServiceImpl extends ServiceImpl<VolunteerOrderMapper, VolunteerOrder> implements IVolunteerOrderService {

    private final IGeneralVolunteerService generalVolunteerService;
    private final CreateVolunteerOrderService createVolunteerOrderService;
    private final ISeckillVolunteerService seckillVolunteerService;
    private final StringRedisTemplate stringRedisTemplate;
    private final RedisIdWorker redisIdWorker;
    private final VolunteerOrderMapper volunteerOrderMapper;
    //初始化秒杀脚本
    private static final DefaultRedisScript<Long> SECKILL_SCRIPT;
    static {
        SECKILL_SCRIPT = new DefaultRedisScript<>();
        SECKILL_SCRIPT.setLocation(new ClassPathResource("seckill.lua"));
        SECKILL_SCRIPT.setResultType(Long.class);
    }
    //异步线程池
    private static final ExecutorService SECKILL_ORDER_EXECUTOR = Executors.newSingleThreadExecutor();



    //在类初始化后 执行 ，因为当这个类初始化好了之后，随时都有可能要执行的
    @PostConstruct
    private void init(){
        //先尝试创建Stream和消费者组。避免nul指针
        createStreamAndConsumerGroup();
        SECKILL_ORDER_EXECUTOR.submit(new VolunteerOrderHandler());
    }
    private void createStreamAndConsumerGroup(){
        try {
            //尝试创建消费者组
            stringRedisTemplate.opsForStream().createGroup("stream.orders","g1");
        } catch (Exception e) {
            //如果Stream，order已经存在，可能会抛出异常，这里直接忽略
            log.debug("如果stream.orders已经存在，可能会抛出异常，这里忽略");
        }
    }
    //用于线程池子处理的任务
    //初始化完毕后，就会从队列中去拿消息
    private class VolunteerOrderHandler implements Runnable{
        /**
         * 基于Stream消息队列，实现异步阻塞队列下单功能
         */
        @Override
        public void run() {
            while (true){
                try {
                    //获取消息队列中的订单信息 XREADGROUP GROUP g1 c1 CCOUNT 1 BLOCK 2000 STREAMS S1 >
                    List<MapRecord<String, Object, Object>> list = stringRedisTemplate.opsForStream().read(
                            Consumer.from("g1","c1"),
                            StreamReadOptions.empty().count(1).block(Duration.ofSeconds(2)),
                            StreamOffset.create("stream.orders", ReadOffset.lastConsumed())
                    );
                    //判断订单信息是否为空
                    if(list == null || list.isEmpty()) {
                        //如果为null,说明没有消息，继续下一次循环
                        continue;
                    }
                    //解析数据
                    MapRecord<String, Object, Object> record = list.get(0);
                    Map<Object, Object> value = record.getValue();
                    VolunteerOrder volunteerOrder = BeanUtil.fillBeanWithMap(value, new VolunteerOrder(),true);
                    //创建订单
                    createVolunteerOrder(volunteerOrder); //解决目标对象直接调用方法，事务失效的问题
                    //createVolunteerOrderService.createVolunteerOrder(volunteerOrder);
                    //确认消息
                    stringRedisTemplate.opsForStream().acknowledge("s1","g1",record.getId());
                } catch (Exception e) {
                    log.error("处理订单异常：",e);
                    //处理异常消息
                    handlePendingList();
                }
            }
        }
    }
    private void handlePendingList() {
        while (true){
            try {
                //获取 pending-list 队列中的订单信息 XREADGROUP GROUP g1 c1 CCOUNT 1 BLOCK 2000 STREAMS S1 0
                List<MapRecord<String, Object, Object>> list = stringRedisTemplate.opsForStream().read(
                        Consumer.from("g1","c1"),
                        StreamReadOptions.empty().count(1),
                        StreamOffset.create("stream.orders", ReadOffset.from("0"))
                );
                //判断订单信息是否为空
                if(list == null || list.isEmpty()) {
                    //如果为null,说明没有消息，继续下一次循环
                    continue;
                }
                //解析数据
                MapRecord<String, Object, Object> record = list.get(0);
                Map<Object, Object> value = record.getValue();
                VolunteerOrder volunteerOrder = BeanUtil.fillBeanWithMap(value, new VolunteerOrder(),true);
                //创建订单
                createVolunteerOrder(volunteerOrder);
                //createVolunteerOrderService.createVolunteerOrder(volunteerOrder);
                //确认消息
                stringRedisTemplate.opsForStream().acknowledge("s1","g1",record.getId());
            } catch (Exception e) {
                log.error("处理pending中的订单异常",e);
                try {
                    //处理异常消息
                    // 延长重试间隔，避免频繁失败
                    Thread.sleep(1000); // 1秒后重试
                } catch (Exception ex) {
                    e.printStackTrace();
                }
            }
        }
    }
    /**
     * 报名限额义工
     * @param volunteerId
     * @return
     */
    @Override
    public Result seckillVolunteer(Long volunteerId) {
        //获取用户
        Long userId = BaseContext.getCurrentId();
        // 检查用户是否已登录
        log.info("用户id：{}",userId);
        if (userId == null) {
            log.error("用户未登录");
            return Result.error("用户未登录");
        }
        //生成义工订单id
        Long orderId = redisIdWorker.nextId("order");
        // 执行lua脚本
        Long result = stringRedisTemplate.execute(
                SECKILL_SCRIPT,
                Collections.emptyList(),
                volunteerId.toString(),userId.toString(),String.valueOf(orderId)
        );
        int r = 0;
        if (result != null) {
            r = result.intValue();
        }
        //判断结果是否为0
        if(r != 0) {
            //不为0，代表没有秒杀资格
            return Result.error(r == 1 ? "库存名额不足" : "不能重复报名");
        }
        /*
         *保存,拼接信息
         */
        VolunteerOrder volunteerOrder = new VolunteerOrder();
        //订单id
        volunteerOrder.setId(orderId);
        //用户id
        volunteerOrder.setUserId(userId);
        //义工id
        volunteerOrder.setVolunteerId(volunteerId);
        return Result.success(orderId);
    }
    /**
     * 创建热门义工信息
     * @param volunteerOrder
     */
    public void createVolunteerOrder(VolunteerOrder volunteerOrder) {
        Long userId = volunteerOrder.getUserId();
        //查询订单
        Long count = query().eq("user_id",userId)
                .eq("volunteer_id",volunteerOrder.getVolunteerId())
                .count();
        //判断是否存在
        if(count > 0) {
            //用户是否已经下单
            log.error("用户已经报名");
            return;
        }
//        UPDATE tb_seckill_volunteer SET stock = stock - 1 WHERE volunteer_id = ?AND stock > 8;
        //扣减库存
        boolean success = seckillVolunteerService.update()
                .setSql("stock = stock - 1")
                .eq("volunteer_id",volunteerOrder.getVolunteerId())
                .gt("stock",1)
                .update();
        //扣减失败
        if (!success) {
            log.error("名额不足");
            return;
        }
        volunteerOrderMapper.saveOrder(volunteerOrder);
    }

    /**
     * 修改义工信息状态
     * @param orderIds
     * @param status
     */
    @Override
    public void alterOrderStatus(List<Long> orderIds, Integer status) {
        if (orderIds == null || orderIds.isEmpty()) {
            return;
        }
        for (Long orderId : orderIds) {
            VolunteerOrder order = new VolunteerOrder();
            order.setId(orderId);
            order.setStatus(OrderStatus.of(status));
            volunteerOrderMapper.alterOrderStatus(order);
        }
    }
    /**
     * 义工信息生成
     * @param volunteerId
     * @return
     */
    @Override
    public Result generaVolunteer(Long volunteerId) {
        //获取用户
        Long userId = BaseContext.getCurrentId();
        // 检查用户是否已登录
        log.info("用户id：{}",userId);
        if (userId == null) {
            log.error("用户未登录");
            return Result.error("用户未登录");
        }
        //查询订单
        Long count = query().eq("user_id",userId)
                .eq("volunteer_id",volunteerId)
                .count();
        //判断是否存在
        if(count > 0) {
            //用户是否已经下单
            log.error("不能重复报名");
            return Result.error("不能重复报名");
        }

        //生成义工订单id
        Long orderId = redisIdWorker.nextId("order");
        //?保存,拼接信息
        VolunteerOrder volunteerOrder = new VolunteerOrder();
        //报名信息id
        volunteerOrder.setId(orderId);
        //用户id
        volunteerOrder.setUserId(userId);
        //义工id
        volunteerOrder.setVolunteerId(volunteerId);
        createGeneraVolunteerOrder(volunteerOrder);
        return Result.success(orderId);
    }

    @Override
    public Result alterMyVolunteerStatus(Integer status, Long orderId) {
        Long userId = BaseContext.getCurrentId();
        if (userId == null) {
            log.error("用户未登录");
        }
        if (status != 2) {
            log.error("用户只有取消权限");
            return Result.error("用户只有取消权限");
        }                                                //535375614840930305
        VolunteerOrder order = getById(orderId);
        if (BeanUtil.isEmpty(order) || order.getUseTime() != null) {
            log.error("要修改的数据不存在 或者 义工信息不存在或已经被核销");
            return Result.error("要修改的数据不存在 或者 义工信息不存在或已经被核销");
        }
//        VolunteerOrder volunteerOrder = new VolunteerOrder();
//        volunteerOrder.setId(orderId);
//        volunteerOrder.setStatus(OrderStatus.of(status));
        //volunteerOrderMapper.alterMyVolunteerStatus(tbVolunteerOrder);
        lambdaUpdate()
                .set(VolunteerOrder::getStatus, status)
                .set(VolunteerOrder::getRefundTime, LocalDateTime.now())
                .eq(VolunteerOrder::getId, orderId)
                .update();
        return Result.success();
    }


    /**
     * 创建日常义工信息
     * @param volunteerOrder
     */
    public void createGeneraVolunteerOrder(VolunteerOrder volunteerOrder) {
        Long userId = volunteerOrder.getUserId();
        //查询订单
        Long count = query().eq("user_id",userId)
                .eq("volunteer_id",volunteerOrder.getVolunteerId())
                .count();
        //判断是否存在
        if(count > 0) {
            //用户是否已经下单
            log.error("用户已经报名");
            return;
        }
//        UPDATE tb_seckill_volunteer SET stock = stock - 1 WHERE volunteer_id = ?AND stock > 8;
        //扣减库存
        boolean success = generalVolunteerService.update()
                .setSql("stock = stock - 1")
                .eq("volunteer_id",volunteerOrder.getVolunteerId())
                .gt("stock",1)
                .update();
        //扣减失败
        if (!success) {
            log.error("名额不足");
            return;
        }
        volunteerOrderMapper.saveOrder(volunteerOrder);
    }
}

