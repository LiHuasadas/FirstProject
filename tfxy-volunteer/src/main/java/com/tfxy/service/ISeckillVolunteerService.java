package com.tfxy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.SeckillVolunteer;

/**
 * <p>
 * 秒杀义工表，与义工是一对一关系 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface ISeckillVolunteerService extends IService<SeckillVolunteer> {

    void saveSeckillVolunteer(SeckillVolunteer seckillVolunteer);

    Integer editKillVolunteer(SeckillVolunteer seckillVolunteer);


}
