package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.AccountsStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 管理员信息
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("admin")
@Schema(name = "Admin对象", description = "管理员的基础信息")
public class Admin implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID（雪花算法生成）")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    @Schema(description = "管理员头像URL", example = "https://example.com/avatars/admin1.jpg")
    private String adminImages;

    @Schema(description = "真实姓名", example = "张三")
    @NotBlank(message = "姓名不能为空")
    @Size(min = 2, max = 20, message = "姓名长度需在2-20字符之间")
    private String name;

    @Schema(description = "登录用户名", example = "admin_zhangsan")
    @NotBlank(message = "用户名不能为空")
    //@Pattern(regexp = "^[a-zA-Z0-9_]{5,20}$", message = "用户名需由字母、数字、下划线组成，长度5-20字符")
    private String username;

    @Schema(description = "登录密码（加密存储）", example = "123456")
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, message = "密码长度不能少于6位")
    private String password;

    @Schema(description = "手机号码", example = "13800138000")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Schema(description = "性别（男/女/未知）", example = "男", allowableValues = {"男", "女", "未知"})
    @Pattern(regexp = "^(男|女|未知)$", message = "性别只能是男、女或未知")
    private String sex;

    @Schema(description = "身份证号码", example = "110101199001011234")
    //@Pattern(regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$",
    //       message = "身份证号格式不正确")
    private String idNumber;


    @Schema(description = "账号状态，默认启用", example = "1")
    //@NotNull(message = "账号状态不能为空")
    private AccountsStatus status;

    @Schema(description = "创建时间", example = "2025-12-02 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2025-12-02 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "创建人ID", example = "1")
    private Long createUser;

    @Schema(description = "修改人ID", example = "1")
    private Long updateUser;
}