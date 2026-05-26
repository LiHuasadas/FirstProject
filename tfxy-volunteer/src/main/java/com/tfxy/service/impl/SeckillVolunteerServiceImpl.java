package com.tfxy.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.SeckillVolunteer;
import com.tfxy.mapper.SeckillVolunteerMapper;
import com.tfxy.service.ISeckillVolunteerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 秒杀义工表，与义工是一对一关系 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@Service
public class SeckillVolunteerServiceImpl extends ServiceImpl<SeckillVolunteerMapper, SeckillVolunteer> implements ISeckillVolunteerService {

    private final SeckillVolunteerMapper seckillVolunteerMapper;

    /**
     * 秒杀义工表，与义工是一对一关系
     * @param seckillVolunteer
     */
    @Override
    public void saveSeckillVolunteer(SeckillVolunteer seckillVolunteer) {
        seckillVolunteerMapper.saveSeckillVolunteer(seckillVolunteer);
    }

    @Override
    public Integer editKillVolunteer(SeckillVolunteer seckillVolunteer) {
        return seckillVolunteerMapper.editKillVolunteer(seckillVolunteer);
    }


}
