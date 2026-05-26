package com.tfxy.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.GeneralVolunteer;
import com.tfxy.mapper.GeneralVolunteerMapper;
import com.tfxy.service.IGeneralVolunteerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 日常义工表（招募人数大于50），与义工是一对一关系 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@Service
public class GeneralVolunteerServiceImpl extends ServiceImpl<GeneralVolunteerMapper, GeneralVolunteer> implements IGeneralVolunteerService {

    private final GeneralVolunteerMapper generalVolunteerMapper;
    @Override
    public void saveGeneralVolunteer(GeneralVolunteer generalVolunteer) {
        generalVolunteerMapper.saveGeneralVolunteer(generalVolunteer);
    }

    @Override
    public void editGeneralVolunteer(GeneralVolunteer generalVolunteer) {
        generalVolunteerMapper.editGeneralVolunteer(generalVolunteer);
    }

    @Override
    public void deleteGeneralVolunteer(Long id) {
        generalVolunteerMapper.deleteGeneralVolunteer(id);
    }
}
