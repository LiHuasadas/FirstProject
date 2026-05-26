package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tfxy.annotation.AutoFill;
import com.tfxy.api.client.AdminClient;
import com.tfxy.constant.MessageConstant;
import com.tfxy.context.BaseContext;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.dto.VolunteerFromDTO;
import com.tfxy.entity.*;
import com.tfxy.enumeration.OperationType;
import com.tfxy.enums.OrderStatus;
import com.tfxy.enums.VolunteerStatus;
import com.tfxy.enums.VolunteerType;
import com.tfxy.exception.BaseException;
import com.tfxy.mapper.VolunteerMapper;
import com.tfxy.query.ExportPageQuery;
import com.tfxy.query.OrderAndUserQuery;
import com.tfxy.query.VolunteerQuery;
import com.tfxy.result.PageResult;
import com.tfxy.service.IGeneralVolunteerService;
import com.tfxy.service.ISeckillVolunteerService;
import com.tfxy.service.IVolunteerOrderService;
import com.tfxy.service.IVolunteerService;
import com.tfxy.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.tfxy.constant.RedisConstant.SECKILL_STOCK_KEY;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@Service
public class VolunteerServiceImpl extends ServiceImpl<VolunteerMapper, Volunteer> implements IVolunteerService {

    private final IVolunteerOrderService orderService;
    private final VolunteerMapper volunteerMapper;
    private final ISeckillVolunteerService seckillVolunteerService;
    private final IGeneralVolunteerService generalVolunteerService;
    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;
    private final AdminClient adminClient;

    /**管理端
     * 新增义工
     * @param volunteerDTO
     * @return
     */
    @Transactional
    @Override
    @AutoFill(OperationType.INSERT)
    public void addVolunteer(VolunteerFromDTO volunteerDTO) {

        //判断招募时间和标题是否重复
        Long count = lambdaQuery()
                .eq(Volunteer::getTitle, volunteerDTO.getTitle())
                .eq(Volunteer::getRulesBegintime, volunteerDTO.getRulesBegintime())
                .eq(Volunteer::getRulesEndtime, volunteerDTO.getRulesEndtime())
                .count();
        if (count > 0) {
            throw new BaseException(MessageConstant.ALREADY_EXISTS);
        }
        //保存义工基本信息
        Volunteer volunteer = new Volunteer();
        BeanUtil.copyProperties(volunteerDTO, volunteer);
        volunteerMapper.saveVolunteer(volunteer);
        //保存义工详细信息
        //获取生成的义工id  去添加详细信息
        Long VolunteerId = volunteer.getId();
        AllTypeVolunteerInfoDTO tbAllVolunteer = volunteerDTO.getAllTypeVolunteerDTO();
        tbAllVolunteer.setVolunteerId(VolunteerId);
        if (volunteerDTO.getType() == VolunteerType.FLASH_SALE) {
            //保存热门义工
            seckillVolunteerService.saveSeckillVolunteer(
                    BeanUtil.copyProperties(tbAllVolunteer, SeckillVolunteer.class));
            //义工信息到Redis中(后续基于消息队列完成异步数据处理)
            stringRedisTemplate.opsForValue()
                    .set(SECKILL_STOCK_KEY+ tbAllVolunteer.getVolunteerId(),tbAllVolunteer.getStock().toString());
        }else {
            //保存日常义工
            generalVolunteerService.saveGeneralVolunteer(
                    BeanUtil.copyProperties(tbAllVolunteer, GeneralVolunteer.class));
        }
    }
    /**
     * 查询已经发布的全部义工数据，进行分页展示（只查询volunteer表）
     * @return ge大于等于 le小于等于
     */
    @Override
    public PageResult<VolunteerVO> adminPageVolunteer(VolunteerQuery query) {

        List<Long> adminId = null;
        if (query.getCreateName() != null && !query.getCreateName().trim().isEmpty()) {
            adminId = adminClient.getAdminId(query.getCreateName());
        }
        //构建条件
        Page<Volunteer> page =query.toMpPageDefaultSortByCreateTimeDesc();
        //查询
        Page<Volunteer> p = lambdaQuery()
                .in(adminId != null,Volunteer::getCreateUser,adminId)
                .like(query.getTitle() != null,Volunteer::getTitle,query.getTitle())
                .ge(query.getRulesBegintime() != null,Volunteer::getRulesBegintime,query.getRulesBegintime())
                .le(query.getRulesEndtime() != null,Volunteer::getRulesEndtime,query.getRulesEndtime())
                .ge(query.getVolunteerValue() != null,Volunteer::getVolunteerValue,query.getVolunteerValue())
                //.le(query.getVolunteerValue() != null,Volunteer::getVolunteerValue,query.getVolunteerValue() + query.getVolunteerValue())
                .eq(query.getType() != null,Volunteer::getType,query.getType())
                .eq(query.getStatus() != null ,Volunteer::getStatus,query.getStatus())
                .page(page);
        //封装返回
        if(BeanUtil.isEmpty(p)){
            //创建空的 Page 对象
            Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
            emptyPage.setTotal(0L);
            return PageResult.empty(emptyPage);
        }
        return PageResult.of(p, VolunteerVO.class);
    }
    /**
     * 管理员 只能修改自己发布的义工信息
     * 用户端
     * 根据id查询自己发布的义工信息
     * @return
     */
    @Override
    public PageResult<VolunteerVO> getVolunteerByAdminId(VolunteerQuery query) {
        Long adminId = BaseContext.getCurrentId();
        //构建条件
        Page<Volunteer> page =query.toMpPageDefaultSortByCreateTimeDesc();
        //查询
        Page<Volunteer> p = lambdaQuery()
                .eq(Volunteer::getCreateUser,adminId)
                .like(query.getTitle() != null,Volunteer::getTitle,query.getTitle())
                .ge(query.getRulesBegintime() != null,Volunteer::getRulesBegintime,query.getRulesBegintime())
                .le(query.getRulesEndtime() != null,Volunteer::getRulesEndtime,query.getRulesEndtime())
                .ge(query.getVolunteerValue() != null,Volunteer::getVolunteerValue,query.getVolunteerValue())
                //.le(query.getVolunteerValue() != null,Volunteer::getVolunteerValue,query.getVolunteerValue() + query.getVolunteerValue())
                .eq(query.getType() != null,Volunteer::getType,query.getType())
                .eq(query.getStatus() != null ,Volunteer::getStatus,query.getStatus())
                .page(page);
        //封装返回
        if(BeanUtil.isEmpty(p)){
            //创建空的 Page 对象
            Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
            emptyPage.setTotal(0L);
            return PageResult.empty(emptyPage);
        }
        return PageResult.of(p, VolunteerVO.class);
    }

    /**
     * 查询时间范围内的义工数据，
     * @return
     */
    @Override
    public List<BusinessDataVO> queryAllVolunteerByTime(LocalDateTime todayStart, LocalDateTime todayEnd) {
        List<Volunteer> volunteer =lambdaQuery()
                .ge(Volunteer::getCreateTime,todayStart)
                .le(Volunteer::getCreateTime,todayEnd)
                .list();
        return BeanUtil.copyToList(volunteer, BusinessDataVO.class);
    }
    @Override
    public List<BusinessDataVO2> queryAllOrderById(List<Long> volunteerIds) {
        return volunteerMapper.queryAllOrderById(volunteerIds);
    }
    @Override
    public Double sumByMap(Map map) {
        return volunteerMapper.sumByMap(map);
    }
    @Override
    public Integer countByMap(Map map) {
        return volunteerMapper.countByMap(map);
    }

    /**
     * 用户端
     * 根据id查询自己报名的义工信息
     * @return
     */
    @Override
    public PageResult<UserAndVolunteerVO> getVolunteerByUserId(VolunteerQuery query) {
        Long userId = query.getUserId();
        if (userId == null) {
            userId = BaseContext.getCurrentId();
            if (userId == null){
                throw new RuntimeException("用户未登录");
            }
        }
        //构建条件
        Page<VolunteerOrder> page = query.toMpPageDefaultSortByCreateTimeDesc();
        //查询
        Page<VolunteerOrder> p = orderService.lambdaQuery()
                .eq(VolunteerOrder::getUserId, userId)
                .le(query.getRulesEndtime() != null, VolunteerOrder::getCreateTime, query.getRulesEndtime())
                .page(page);
        //封装返回
        if (BeanUtil.isEmpty(p)) {
            //创建空的 Page 对象
            Page<Volunteer> emptyPage = new Page<>(query.getPageNo(), query.getPageSize());
            emptyPage.setTotal(0L);
            return PageResult.empty(emptyPage);
        }
        List<VolunteerOrder> records = p.getRecords();
        Set<Long> volunteerIds = new HashSet<>();
        // 3.1.获取数据的id集合
        for (VolunteerOrder q : records) {
            volunteerIds.add(q.getVolunteerId());
        }
        // 根据ID列表查询义工信息
        List<Volunteer> volunteers = listByIds(volunteerIds);
        // 构建义工ID到义工实体的映射
        Map<Long, Volunteer> orderVolunteerMap = new HashMap<>();
        if (CollUtil.isNotEmpty(volunteers)) {
            orderVolunteerMap = volunteers.stream().collect(Collectors.toMap(Volunteer::getId, u -> u));
        }
        // 转换为VO对象
        List<UserAndVolunteerVO> voList = new ArrayList<>(records.size());
        for (VolunteerOrder order : records) {
            // 获取对应的义工信息
            Volunteer orderVol = orderVolunteerMap.get(order.getVolunteerId());
            if (orderVol != null) {
                // 将义工信息拷贝到VO
                UserAndVolunteerVO vo = BeanUtil.copyProperties(order, UserAndVolunteerVO.class);
                vo.setId(orderVol.getId());
                vo.setTitle(orderVol.getTitle());
                vo.setVolunteerImages(orderVol.getVolunteerImages());
                vo.setSubTitle(orderVol.getSubTitle());
                vo.setVolunteerValue(orderVol.getVolunteerValue());
                vo.setType(orderVol.getType());
                vo.setOrderId(order.getId());
                voList.add(vo);
            }
        }
        // 构造返回的Page对象
        Page<UserAndVolunteerVO> resultPage = new Page<>(p.getCurrent(), p.getSize(), p.getTotal());
        resultPage.setRecords(voList);
        return PageResult.of(resultPage, UserAndVolunteerVO.class);
    }



    @Override
    public List<Long> queryVolunteerTitle(String volunteerTitle) {
        LambdaQueryChainWrapper<Volunteer> volunteerList = lambdaQuery().like(Volunteer::getTitle, volunteerTitle);
        return volunteerList.list()
                .stream()
                .map(Volunteer::getId)
                .collect(Collectors.toList());
    }

    @Override
    public List<BusinessDataVO> getVolunteerInfoList(Set<Long> vIds) {
        List<Volunteer> volunteers = listByIds(vIds);
        return BeanUtil.copyToList(volunteers, BusinessDataVO.class);
    }

    @Override
    public PageResult<BusinessDataVO> exportPage(ExportPageQuery query) {

        if(BeanUtil.isEmpty(query)){
            throw new RuntimeException("参数错误");
        }
        //将 begin 日期转换为当天的开始时间（00:00:00）
        LocalDateTime todayStart = query.getBegin().atStartOfDay();
        LocalDateTime todayEnd = query.getEnd().atTime(23, 59, 59, 999_000_000);
        
        Page<Volunteer> p =  query.toMpPageDefaultSortByCreateTimeDesc();
        Page<Volunteer> page = lambdaQuery()
                .like(query.getTitle() != null,Volunteer::getTitle,query.getTitle())
                .ge(Volunteer::getCreateTime,todayStart)
                .le(Volunteer::getCreateTime,todayEnd)
                .page(p);
        
        return PageResult.of(page, BusinessDataVO.class);
    }

    /**
     * 管理端修改义工状态
     * @param volunteerId
     * @param status
     */
    @Override
    public void alterVolunteerStatus(Long volunteerId, Integer status) {
        Volunteer volunteer = new Volunteer();
        volunteer.setId(volunteerId);
        volunteer.setStatus(VolunteerStatus.of(status));
        if (!Objects.equals(BaseContext.getCurrentId(), getById(volunteerId).getCreateUser())) {
            throw new BaseException(MessageConstant.USER_NOT_LOGIN);
        }
        volunteerMapper.alterVolunteerStatus(volunteer);
    }
    /**
     * 义工详情
     * @param volunteerId
     * @return
     */
    @Override
    @Transactional
    public VolunteerVO queryDetailsById(Long volunteerId) {
        AllTypeVolunteerInfoVo allTypeVolunteerInfoVo = new AllTypeVolunteerInfoVo();
        VolunteerVO volunteerVO = new VolunteerVO();
        //构造Redis中的key,规则：volunteerDetails_义工id
        String key = "volunteerDetails_:" + volunteerId;
        //查询redis中是否有义工数据
        // 从 Redis 获取 JSON 字符串
        String volunteerJson = stringRedisTemplate.opsForValue().get(key);
        if (volunteerJson != null && !volunteerJson.isEmpty()) {
            try {
                // 将 JSON 字符串反序列化为 VolunteerDTO 对象
                volunteerVO = objectMapper.readValue(volunteerJson, VolunteerVO.class);
            } catch (Exception e) {
                // 处理反序列化异常（如 JSON 格式错误）
                e.printStackTrace();
                // 可选：删除 Redis 中错误的缓存数据
                stringRedisTemplate.delete(key);
            }
            return volunteerVO;
        }

        Volunteer volunteer = getById(volunteerId);
        BeanUtil.copyProperties(volunteer, volunteerVO);

        Admin admin = adminClient.getAdminNameById(volunteerVO.getCreateUser());
        volunteerVO.setCreateName(admin.getName());
        volunteerVO.setAdminImages(admin.getAdminImages());
        volunteerVO.setUpdateName(adminClient.getAdminNameById(volunteerVO.getUpdateUser()).getName());
        //?volunteerVO.setId(volunteerId);

        if(volunteerVO.getType().equals(VolunteerType.FLASH_SALE)) {
            SeckillVolunteer seckillVolunteer = seckillVolunteerService.getById(volunteerId);
            BeanUtil.copyProperties(seckillVolunteer,allTypeVolunteerInfoVo);
        }
        if(volunteerVO.getType().equals(VolunteerType.GENERAL)){
            GeneralVolunteer generalVolunteer = generalVolunteerService.getById(volunteerId);
            BeanUtil.copyProperties(generalVolunteer,allTypeVolunteerInfoVo);
        }
        volunteerVO.setAllTypeVolunteerInfoVo(allTypeVolunteerInfoVo);
        //使用stringRedisTemplate存储JSON字符串
        try {
            String json = objectMapper.writeValueAsString(volunteerVO);
            stringRedisTemplate.opsForValue().set(key, json);
        } catch (Exception e) {
            log.error("序列化义工对象失败", e);
        }
        return volunteerVO;
    }
    /**
     * 义工编辑 义工id必须传递
     * @param id
     * @return
     */
    @Override
    public VolunteerVO queryEditByIdAndType(Long id) {

        Volunteer volunteer = getById(id);
        VolunteerVO volunteerVO = new VolunteerVO();
        BeanUtil.copyProperties(volunteer, volunteerVO);
        Admin admin = adminClient.getAdminNameById(volunteerVO.getCreateUser());
        volunteerVO.setCreateName(admin.getName());
        volunteerVO.setAdminImages(admin.getAdminImages());
        volunteerVO.setUpdateName(adminClient.getAdminNameById(volunteerVO.getUpdateUser()).getName());

        AllTypeVolunteerInfoVo allTypeVolunteerInfoVo = new AllTypeVolunteerInfoVo();
        if(volunteerVO.getType().equals(VolunteerType.FLASH_SALE)) {
            BeanUtil.copyProperties(seckillVolunteerService.getById(id),allTypeVolunteerInfoVo);
            volunteerVO.setAllTypeVolunteerInfoVo(allTypeVolunteerInfoVo);
        }
        if(volunteerVO.getType().equals(VolunteerType.GENERAL)){
            BeanUtil.copyProperties(generalVolunteerService.getById(id),allTypeVolunteerInfoVo);
            volunteerVO.setAllTypeVolunteerInfoVo(allTypeVolunteerInfoVo);
        }
        return volunteerVO;
    }
    @Transactional
    @Override
    public void editVolunteer(VolunteerFromDTO volunteerDTO) {
        if(BeanUtil.isEmpty(volunteerDTO)){
            log.error("义工数据为空");
            return;
        }
        if (!Objects.equals(BaseContext.getCurrentId(), getById(volunteerDTO.getId()).getCreateUser())) {
            throw new BaseException(MessageConstant.USER_NOT_LOGIN);
        }

        Volunteer volunteer = new Volunteer();
        BeanUtils.copyProperties(volunteerDTO,volunteer);
        volunteerMapper.editVolunteer(volunteer);

        if(volunteerDTO.getType().equals(VolunteerType.FLASH_SALE)) {
            SeckillVolunteer seckillVolunteer = new SeckillVolunteer();
            BeanUtils.copyProperties(volunteerDTO.getAllTypeVolunteerDTO(),seckillVolunteer);
            seckillVolunteer.setVolunteerId(volunteerDTO.getId());
            Integer count = seckillVolunteerService.editKillVolunteer(seckillVolunteer);
            if(count.equals(0)){
                seckillVolunteerService.saveSeckillVolunteer(seckillVolunteer);
                generalVolunteerService.deleteGeneralVolunteer(volunteerDTO.getId());
            }
            //需要更新Redis的stock缓存
            stringRedisTemplate.delete(SECKILL_STOCK_KEY + volunteerDTO.getId());
            stringRedisTemplate.opsForValue().set(SECKILL_STOCK_KEY + volunteerDTO.getId(),
                    seckillVolunteer.getStock().toString());
        }
        if(volunteerDTO.getType().equals(VolunteerType.GENERAL)){
            GeneralVolunteer generalVolunteer = new GeneralVolunteer();
            BeanUtils.copyProperties(volunteerDTO.getAllTypeVolunteerDTO(),generalVolunteer);
            generalVolunteer.setVolunteerId(volunteerDTO.getId());
            generalVolunteerService.editGeneralVolunteer(generalVolunteer);
        }
        //修改操作，需要删除Redis缓存
        stringRedisTemplate.delete("volunteerDetails_:" + volunteerDTO.getId());
    }

    /**
     * 义工订单和学生信息查询
     * @param query
     * @return
     */
    @Override
    public PageResult<OrderAndUserVO> queryPageOrderAndStudent(OrderAndUserQuery query) {
        // 使用MyBatis-Plus分页查询
        Page<OrderAndUserVO> page = new Page<>(query.getPageNo(), query.getPageSize());
        // 确保XML中有对应的分页查询语句
        Page<OrderAndUserVO> result = volunteerMapper.queryPageOrderAndStudent(page, query);
        return PageResult.of(result, OrderAndUserVO.class);
    }
    /**
     * 获取义工总时长
     * @param userId
     * @return
     */
    @Override
    public Integer getVolunteerValueById(Long userId) {
        //获取已经完成的义工id集合
        List<VolunteerOrder> list = orderService.lambdaQuery().eq(VolunteerOrder::getUserId, userId)
                .eq(VolunteerOrder::getStatus, OrderStatus.COMPLETE)
                .list();
        List<Long> volunteerIds = list.stream()//创建了一个可进行链式操作的数据管道
                .map(volunteerOrder -> volunteerOrder.getVolunteerId())//映射转换，将一种类型的对象转换为另一种类型
                .collect(Collectors.toList());//收集器，将流中的元素收集到新的集合中 //map()	普通转换	Stream<T>
        Integer totalVolunteerValue = lambdaQuery()
                .in(Volunteer::getId, volunteerIds)
                .list()
                .stream()
                .mapToInt(Volunteer::getVolunteerValue)//mapToInt()	专用于int转换	IntStream
                .sum();
        if(volunteerIds.isEmpty()){
            return 0;
        }
        return totalVolunteerValue;
    }


}
