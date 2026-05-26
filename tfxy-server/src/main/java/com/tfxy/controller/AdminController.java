package com.tfxy.controller;
import com.tfxy.dto.AdminFromDTO;
import com.tfxy.dto.AdminLoginDTO;
import com.tfxy.entity.Admin;
import com.tfxy.result.Result;
import com.tfxy.service.IAdminService;
import com.tfxy.vo.AdminLoginVO;
import com.tfxy.vo.VolunteerVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


/**
 * <p>
 * 管理员信息 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
@Tag(name = "管理员管理接口", description = "管理员登录、注册、信息查询等接口")
public class AdminController {

    private final IAdminService adminService;

    /** 功能一
     * 管理员登录
     * @param adminLoginDTO
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "管理员登录", description = "管理员通过用户名密码登录系统")
    public Result<AdminLoginVO> login(@RequestBody AdminLoginDTO adminLoginDTO){
        log.info("管理员登录：{}",adminLoginDTO);
        return Result.success(adminService.login(adminLoginDTO));
    }
    /** 功能二
     * 管理员注册
     * @param adminDTO
     * @return
     */
    @Operation(summary = "管理员账号注册", description = "创建新的管理员账号")
    @PostMapping("/register")
    public Result register(@RequestBody AdminFromDTO adminDTO){
        adminService.register(adminDTO);
        return Result.success();
    }
    /**功能 三
     * 管理员详细信息
     * 根据id查询
     * @return
     */
    @Operation(summary = "管理员查询自己信息", description = "获取当前登录管理员的详细信息")
    @GetMapping("/getAdminById")
    public Result<Admin> getAdminById(){
        // MyBatis-Plus 提供的通用查询方法
        return Result.success(adminService.getAdminById());
    }



    //提供AdminClient接口
    @Operation(summary = "查询管理员名称")
    @GetMapping("/getAdminNameById/{id}")
    public Admin getAdminNameById(@PathVariable("id") Long id){
        return adminService.getAdminNameById(id);
    }
    //提供AdminClient接口
    @Operation(summary = "查询管理员名称")
    @GetMapping("/getBatchNameById/{ids}")
    public Map<Long, String> getBatchNameById(@PathVariable("ids") List<Long> ids){
        return adminService.getBatchNameById(ids);
    }
    //提供AdminClient接口
    @Operation(summary = "根据名称查询管理员id")
    @GetMapping("/getAdminId/{name}")
    public List<Long> getAdminId(@PathVariable("name") String name){
        return adminService.getAdminId(name);
    }
}
