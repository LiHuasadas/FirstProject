package com.tfxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增用户DTO")
public class UserFromDTO {

    @Schema(description = "学号", example = "20230001")
    private String idNumber;

    @Schema(description = "姓名", example = "李四")
    private String name;

    @Schema(description = "用户名", example = "user_lisi")
    private String username;

    @Schema(description = "学生头像", example = "https://example.com/avatars/user1.jpg")
    private String userImages;

    @Schema(description = "密码", example = "123456")
    private String password;

    @Schema(description = "手机号", example = "13900139000")
    private String phone;

    @Schema(description = "性别", example = "女")
    private String sex;
}
