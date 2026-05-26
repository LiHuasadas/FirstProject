package com.tfxy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.dto.UserFromDTO;
import com.tfxy.dto.UserLoginDTO;
import com.tfxy.entity.User;
import com.tfxy.result.Result;
import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.UserLoginVO;

import java.util.List;

/**
 * <p>
 * 用户信息 服务类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
public interface IUserService extends IService<User> {

    UserLoginVO login(UserLoginDTO userLoginDTO);

    Result register(UserFromDTO userDTO);

    UserAndSchoolVO queryStudentDetailsById(Long userId);

    void alterStudentStatus(Long userId, Integer status);

    User getIdNumberById(Long userId);

    List<User> listBatchByIds(List<Long> userIds);
}
