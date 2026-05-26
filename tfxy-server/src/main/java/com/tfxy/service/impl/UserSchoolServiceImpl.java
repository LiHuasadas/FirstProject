package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.tfxy.entity.UserSchool;
import com.tfxy.mapper.UserSchoolMapper;
import com.tfxy.service.IUserSchoolService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.UserAndSchoolVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-11
 */
@RequiredArgsConstructor
@Service
public class UserSchoolServiceImpl extends ServiceImpl<UserSchoolMapper, UserSchool> implements IUserSchoolService {

    private final UserSchoolMapper userSchoolMapper;
    @Override
    public UserAndSchoolVO getSchoolAndUser(String idNumber) {
        UserAndSchoolVO userAndSchoolVO = new UserAndSchoolVO();
        UserSchool userSchool = lambdaQuery().eq(UserSchool::getIdNumber, idNumber).one();
        BeanUtil.copyProperties(userSchool, userAndSchoolVO);
        userAndSchoolVO.setCreateClassTime(userSchool.getCreateTime());
        userAndSchoolVO.setUpdateClassTime(userSchool.getUpdateTime());
        return userAndSchoolVO;
    }

    @Override
    public void joinSchoolClass(UserSchool userSchool) {
        userSchoolMapper.joinSchoolClass(userSchool);
    }
}
