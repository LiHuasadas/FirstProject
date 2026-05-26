package com.tfxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Schema(description = "用户登录DTO")
public class UserLoginDTO {

    @Schema(description = "密码", example = "123456")
    private String password;

    @Schema(description = "用户名", example = "zhangsan")
    private String username;
}
