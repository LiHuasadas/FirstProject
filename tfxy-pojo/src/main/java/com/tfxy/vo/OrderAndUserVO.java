package com.tfxy.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.AccountsStatus;
import com.tfxy.enums.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "用户和义工信息VO")
public class OrderAndUserVO {

    //先根据volunteerId查询volunteer_order表,获取userId
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "选定的义工id", example = "2001")
    private Long volunteerId;
    @Schema(description = "义工状态（0-未确认：1-已确认；2-已取消）", example = "1")
    private OrderStatus volunteerStatus;
    @Schema(description = "下单时间", example = "2025-12-01 09:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "核销时间", example = "2025-12-06 10:00:00")
    private LocalDateTime useTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "取消时间", example = "2025-12-05 15:00:00")
    private LocalDateTime refundTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "更新时间", example = "2025-12-01 10:00:00")
    private LocalDateTime updateTime;

    //查询user表,再根据userId查询user表
    @Schema(description = "学号", example = "20230001")
    private String idNumber;
    @Schema(description = "姓名", example = "李四")
    private String name;
    @Schema(description = "性别", example = "女")
    private String sex;
    @Schema(description = "手机号", example = "13900139000")
    private String phone;
    @Schema(description = "用户账号状态 0:禁用，1:启用", example = "1")
    private AccountsStatus userStatus;

    //再根据idNumber，查询user_school表，获取schoolId
    @Schema(description = "学校id", example = "10")
    private Long schoolId;

    //再根据schoolId，查询school表
//    @Schema(description = "学校id", example = "10")
//    private Long id;
    @Schema(description = "学校名称", example = "清华大学")
    private String schoolName;
    @Schema(description = "所在校区", example = "海淀校区")
    private String campus;
    @Schema(description = "学院名称", example = "计算机科学与技术学院")
    private String college;
    @Schema(description = "辅导员名称", example = "李老师")
    private String counselor;
    @Schema(description = "学历层次，例如：本科、专科", example = "本科")
    private String education;
    @Schema(description = "所在年级，例如：2023", example = "2023")
    private String grade;
    @Schema(description = "所在班级，例如：计算机科学与技术05班", example = "计算机科学与技术05班")
    private String className;


    @Schema(description = "学生头像", example = "https://example.com/avatars/user1.jpg")
    private String userImages;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "学生账号创建时间", example = "2025-11-30 10:00:00")
    private LocalDateTime createUserTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "学生账号更新时间", example = "2025-11-30 11:00:00")
    private LocalDateTime updateUserTime;
    @Schema(description = "学生账号创建人", example = "1")
    private Long createUser;
    @Schema(description = "学生账号创建人名称")
    private String createName;
    @Schema(description = "学生账号修改人", example = "1")
    private Long updateUser;
    @Schema(description = "学生账号修改人名称")
    private String updateName;
}
