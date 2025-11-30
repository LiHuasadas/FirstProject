package com.tfxy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理员登录DTO")
public class AdminLoginDTO {

    @ApiModelProperty("密码")
    private String password;

    @ApiModelProperty("用户名")
    private String username;
}
