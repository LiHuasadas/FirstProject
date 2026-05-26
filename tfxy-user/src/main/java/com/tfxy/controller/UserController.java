package com.tfxy.controller;


import com.tfxy.dto.UserFromDTO;
import com.tfxy.dto.UserLoginDTO;
import com.tfxy.entity.User;
import com.tfxy.result.Result;
import com.tfxy.service.IUserService;
import com.tfxy.vo.UserAndSchoolVO;
import com.tfxy.vo.UserLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 用户信息 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-12-02
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {

    private final IUserService userService;

    /**
     * 用户登录
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户通过用户名密码登录系统")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO){
        log.info("用户登录：{}",userLoginDTO);

        return Result.success(userService.login(userLoginDTO));
    }
    /**
     * 用户注册
     * @param userDTO
     * @return
     */
    @Operation(summary = "用户账号注册", description = "创建新的用户账号")
    @PostMapping("/register")
    public Result register(@RequestBody UserFromDTO userDTO){
        userService.register(userDTO);
        return Result.success();
    }
    /** 用户端，管理端
     * 用户详情功能（查询用户And学校信息的功能）
     */
    @Operation(summary = "学生详情")
    @GetMapping("/queryStudentDetailsById/{userId}")
    public Result<UserAndSchoolVO> queryStudentDetailsById(@PathVariable("userId") Long userId){
        return Result.success(userService.queryStudentDetailsById(userId));
    }
    /**
     * 管理端 禁用启用学生账号
     * @param userId
     * @param status
     * @return
     */
    @Operation(summary = "禁用启用用户账号")
    @PutMapping("/alterStudentStatus/{userId}/{status}")
    public Result alterStudentStatus(@PathVariable("userId") Long userId,
                                     @PathVariable("status") Integer status){
        log.info("禁用启用学生账号，参数为：{}", userId);
        userService.alterStudentStatus(userId,status);
        return Result.success();
    }



    //提供userClient接口
    @Operation(summary = "根据用户id查询用户学号")
    @GetMapping("/getIdNumberById/{userId}")
    public Result<User> getIdNumberById(@PathVariable("userId") Long userId){
        return Result.success(userService.getIdNumberById(userId));
    }
    //提供userClient接口
    @Operation(summary = "根据用户id批量查询用户信息")
    @GetMapping("/listByIds")
    public Result<List<User>> listByIds(@RequestParam("userIds") List<Long> userIds){
        return Result.success(userService.listBatchByIds(userIds));
    }
}
