package com.tfxy.service;

import com.tfxy.entity.UserSchool;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.UserAndSchoolVO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-12-11
 */
public interface IUserSchoolService extends IService<UserSchool> {

    UserAndSchoolVO getSchoolAndUser(String idNumber);

    void joinSchoolClass(UserSchool userSchool);
}
