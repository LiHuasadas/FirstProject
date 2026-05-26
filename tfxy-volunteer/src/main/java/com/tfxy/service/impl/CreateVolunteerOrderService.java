package com.tfxy.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.entity.VolunteerOrder;
import com.tfxy.mapper.VolunteerOrderMapper;
import com.tfxy.service.ISeckillVolunteerService;
import com.tfxy.service.IVolunteerOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * 解决事务失效的方法 创建订单服务
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CreateVolunteerOrderService extends ServiceImpl<VolunteerOrderMapper, VolunteerOrder>{

    private final VolunteerOrderMapper volunteerOrderMapper;
    private final ISeckillVolunteerService seckillVolunteerService;

    /**
     * 创建订单
     * @param volunteerOrder
     */
    @Transactional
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
}
