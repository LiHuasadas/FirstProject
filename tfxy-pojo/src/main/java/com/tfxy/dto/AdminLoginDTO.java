package com.tfxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "管理员登录DTO")
public class AdminLoginDTO {

    @Schema(description = "密码", example = "Admin@123456")
    private String password;

    @Schema(description = "用户名", example = "admin_zhangsan")
    private String username;
}