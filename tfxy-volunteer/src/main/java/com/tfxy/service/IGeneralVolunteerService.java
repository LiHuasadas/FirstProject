package com.tfxy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.dto.AllTypeVolunteerInfoDTO;
import com.tfxy.entity.GeneralVolunteer;

/**
 * <p>
 * 日常义工表（招募人数大于50），与义工是一对一关系 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface IGeneralVolunteerService extends IService<GeneralVolunteer> {

    void saveGeneralVolunteer(GeneralVolunteer generalVolunteer);

    void editGeneralVolunteer(GeneralVolunteer generalVolunteer);

    void deleteGeneralVolunteer(Long id);
}
