package com.tfxy.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.tfxy.api.client.AdminClient;
import com.tfxy.api.client.VolunteerClient;
import com.tfxy.constant.JwtClaimsConstant;
import com.tfxy.constant.MessageConstant;
import com.tfxy.constant.PasswordConstant;
import com.tfxy.dto.UserFromDTO;
import com.tfxy.dto.UserLoginDTO;
import com.tfxy.entity.User;
import com.tfxy.enums.AccountsStatus;
import com.tfxy.exception.AccountLockedException;
import com.tfxy.exception.AccountNotFoundException;
import com.tfxy.exception.BaseException;
import com.tfxy.exception.PasswordErrorException;
import com.tfxy.mapper.UserMapper;
import com.tfxy.properties.JwtProperties;
import com.tfxy.result.Result;
import com.tfxy.service.IUserService;
import com.tfxy.util.JwtUtil;
import com.tfxy.vo.OrderAndUserVO;
import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.UserLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户信息 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@RequiredArgsConstructor
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService{


    private final VolunteerClient volunteerClient;
    private final AdminClient adminClient;
    private final UserMapper userMapper;
    private final JwtProperties jwtProperties;

    /**
     * 用户登录
     * @param userLoginDTO
     * @return
     */
    @Override
    public UserLoginVO login(UserLoginDTO userLoginDTO) {
        log.info("用户登录：{}",userLoginDTO);

        String username =  userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();
        User user = lambdaQuery().eq(User::getUsername,username).one();
        //Admin tbAdmin = adminMapper.getByUserName(username);
        //处理各种异常情况（用户名不存在，密码不对，账号被锁定）
        if(BeanUtil.isEmpty(user)){
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        //密码对比
        //对前端传过来的明文密码进行md5加密
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(user.getPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        if(user.getStatus() == AccountsStatus.ENABLE){
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //登录成功后，生成JWT令牌
        Map<String,Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID, user.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                claims);

        //封装返回对象，加入token令牌
        return UserLoginVO.builder()
                .id(user.getId())
                .userName(user.getUsername())
                .name(user.getName())
                .token(token)
                .build();
    }
    /**
     * 用户注册
     * @param userDTO
     */
    @Override
    public Result register(UserFromDTO userDTO) {
        //校验表单数据
        if(BeanUtil.isEmpty(userDTO)){
            throw new BaseException(MessageConstant.FROM_DATA_NOT_FOUND);
        }
        //判断当前用户名是否已经存在
        User user = new User();
        BeanUtils.copyProperties(userDTO, user);
        Long count = lambdaQuery().eq(User::getUsername, user.getUsername()).count();
        //int count =query().eq("username", admin.getUsername()).count();
        if(count > 0){
            throw new BaseException(MessageConstant.ALREADY_EXISTS);
        }

        //设置账号的状态。默认是正常状态，1表示正常，0表示被锁定
        user.setStatus(AccountsStatus.DISABLE);
        //设置默认密码,并且进行md5加密
        user.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        userMapper.register(user);
        return Result.success("注册成功，请返回登录");
    }
    /**
     * 根据用户id查询用户与学校信息(用户详情)
     * @param userId
     * @return
     */
    @Override
    public UserAndSchoolVO queryStudentDetailsById(Long userId) {
        if (userId == null){
            return null;
        }
        User user = getById(userId);
        if(BeanUtil.isEmpty(user)){
            return null;
        }
        UserAndSchoolVO data = adminClient.getSchoolAndUser(user.getIdNumber()).getData();
        data.setUserId(userId);
        data.setCreateName(user.getName());
        data.setUpdateName(adminClient.getAdminNameById(data.getUpdateUser()).getName());
        data.setCreateUserTime(user.getCreateTime());
        data.setUpdateUserTime(user.getUpdateTime());
        BeanUtils.copyProperties(user, data);
        return data;
    }
    /**
     * 修改用户状态
     * @param userId
     * @param status
     */
    @Override
    public void alterStudentStatus(Long userId, Integer status) {
        User user = new User();
        user.setId(userId);
        user.setStatus(AccountsStatus.of(status));
        userMapper.alterStudentStatus(user);
    }

    @Override
    public User getIdNumberById(Long userId) {
        return getById(userId);
    }

    @Override
    public List<User> listBatchByIds(List<Long> userIds) {
        if (CollectionUtils.isEmpty(userIds)) {
            return Collections.emptyList();
        }
        return listByIds(userIds);
    }


}
