package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.AccountsStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("user")
@Schema(name = "User对象", description = "用户信息")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键", example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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

    @Schema(description = "状态 0:禁用，1:启用", example = "1")
    private AccountsStatus status;

    @Schema(description = "学生账号创建时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "学生账号更新时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "学生账号创建人", example = "1")
    private Long createUser;

    @Schema(description = "学生账号修改人", example = "1")
    private Long updateUser;

}