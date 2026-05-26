package com.tfxy.service.impl;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.tfxy.constant.JwtClaimsConstant;
import com.tfxy.constant.MessageConstant;
import com.tfxy.constant.PasswordConstant;
import com.tfxy.context.BaseContext;
import com.tfxy.dto.AdminFromDTO;
import com.tfxy.dto.AdminLoginDTO;
import com.tfxy.entity.Admin;
import com.tfxy.enums.AccountsStatus;
import com.tfxy.exception.AccountLockedException;
import com.tfxy.exception.AccountNotFoundException;
import com.tfxy.exception.BaseException;
import com.tfxy.exception.PasswordErrorException;
import com.tfxy.mapper.AdminMapper;
import com.tfxy.properties.JwtProperties;
import com.tfxy.result.Result;
import com.tfxy.service.IAdminService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tfxy.util.JwtUtil;
import com.tfxy.vo.AdminLoginVO;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * <p>
 * 管理员信息 服务实现类
 * </p>
 * @author author
 * @since 2025-11-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements IAdminService {

    private final JwtProperties jwtProperties;
    private final AdminMapper adminMapper;

    /**
     * 管理员登录
     *
     * @param adminLoginDTO
     * @return
     */
    @Override
    public AdminLoginVO login(AdminLoginDTO adminLoginDTO) {
        String username =  adminLoginDTO.getUsername();
        String password = adminLoginDTO.getPassword();
        Admin admin = lambdaQuery().eq(Admin::getUsername,username).one();
        //Admin tbAdmin = adminMapper.getByUserName(username);
        //处理各种异常情况（用户名不存在，密码不对，账号被锁定）
        if(BeanUtil.isEmpty(admin)){
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        //密码对比
        //对前端传过来的明文密码进行md5加密
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(admin.getPassword())){
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        if(admin.getStatus() == AccountsStatus.ENABLE){
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //登录成功后，生成JWT令牌
        Map<String,Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.ADMIN_ID, admin.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        //封装返回对象，加入token令牌
        return AdminLoginVO.builder()
                .id(admin.getId())
                .userName(admin.getUsername())
                .name(admin.getName())
                .token(token)
                .build();
    }
    /**
     * 管理员注册
     * @param adminDTO
     * @return
     */
    @Override
    public Result register(AdminFromDTO adminDTO) {

        //校验表单数据
        if(BeanUtil.isEmpty(adminDTO)){
           throw new BaseException(MessageConstant.FROM_DATA_NOT_FOUND);
        }
        //判断当前用户名是否已经存在
        Admin admin = new Admin();
        BeanUtils.copyProperties(adminDTO, admin);
        Long count = lambdaQuery().eq(Admin::getUsername, admin.getUsername()).count();
        //int count =query().eq("username", admin.getUsername()).count();
        if(count > 0){
            throw new BaseException(MessageConstant.ALREADY_EXISTS);
        }
        //设置id
        admin.setId(IdWorker.getId());
        //设置账号的状态。默认是正常状态，1表示正常，0表示被锁定
        admin.setStatus(AccountsStatus.DISABLE);
        //设置默认密码,并且进行md5加密
        admin.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
        adminMapper.register(admin);
        return Result.success("注册成功，请返回登录");
    }
    /**
     * 管理员详细信息
     * @return
     */
    @Override
    public Admin getAdminById() {
        if(BaseContext.getCurrentId() == null){
            throw new BaseException(MessageConstant.USER_NOT_LOGIN);
        }
        return getById(BaseContext.getCurrentId());
    }

    @Override
    public Admin getAdminNameById(Long id) {
        return getById(id);

    }

    @Override
    public List<Long> getAdminId(String name) {
        return lambdaQuery().like(Admin::getName, name)
                .list()
                .stream()
                .map(admin -> admin.getId())
                .collect(Collectors.toList());
    }

    @Override
    public Map<Long, String> getBatchNameById(List<Long> ids) {
        // 参数检查
        if (CollectionUtils.isEmpty(ids)) {
            return Collections.emptyMap();
        }
        // 使用Collectors.toMap直接构建Map
        return lambdaQuery()
                .in(Admin::getId, ids)
                .list()
                .stream()
                .collect(Collectors.toMap(
                        Admin::getId,      // Key: 用户ID
                        Admin::getName     // Value: 用户名
                ));
    }
}
