package com.tfxy.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "管理员登录VO")
public class AdminLoginVO {

    @Schema(description = "主键值", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "admin_zhangsan")
    private String userName;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "jwt令牌", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;
}