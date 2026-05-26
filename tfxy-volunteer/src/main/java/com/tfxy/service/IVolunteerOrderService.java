package com.tfxy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.entity.VolunteerOrder;
import com.tfxy.result.Result;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface IVolunteerOrderService extends IService<VolunteerOrder> {

    Result seckillVolunteer(Long volunteerId);

    void alterOrderStatus(List<Long> id, Integer status);

    Result generaVolunteer(Long volunteerId);

    Result alterMyVolunteerStatus(Integer status, Long orderId);
}
