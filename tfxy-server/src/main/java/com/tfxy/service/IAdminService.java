package com.tfxy.service;
import com.tfxy.dto.AdminFromDTO;
import com.tfxy.dto.AdminLoginDTO;
import com.tfxy.entity.Admin;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tfxy.result.Result;
import com.tfxy.vo.AdminLoginVO;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 管理员信息 服务类
 * </p>
 * @author author
 * @since 2025-11-30
 */
public interface IAdminService extends IService<Admin> {

    AdminLoginVO login(AdminLoginDTO adminLoginDTO);

    Result register(AdminFromDTO adminDTO);

    Admin getAdminById();

    Admin getAdminNameById(Long id);


    List<Long> getAdminId(String name);

    Map<Long, String> getBatchNameById(List<Long> ids);
}
