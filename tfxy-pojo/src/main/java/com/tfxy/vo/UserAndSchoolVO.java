package com.tfxy.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.AccountsStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学校与用户视图实体VO")
public class UserAndSchoolVO {

    //查询user_school表
    @Schema(description = "学校id", example = "10")
    private Long schoolId;
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "加入班级时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createClassTime;
    @Schema(description = "修改时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateClassTime;

    //查询user表 根据userId
    @Schema(description = "学号", example = "20230001")
    private String idNumber;
    @Schema(description = "姓名", example = "李四")
    private String name;
    @Schema(description = "用户名", example = "user_lisi")
    private String username;
    @Schema(description = "学生头像", example = "https://example.com/avatars/user1.jpg")
    private String userImages;
    @Schema(description = "手机号", example = "13900139000")
    private String phone;
    @Schema(description = "性别", example = "女")
    private String sex;
    @Schema(description = "状态 0:禁用，1:启用", example = "1")
    private AccountsStatus status;
    @Schema(description = "学生账号创建时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createUserTime;
    @Schema(description = "学生账号更新时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateUserTime;
    @Schema(description = "学生账号创建人", example = "1")
    private Long createUser;
    @Schema(description = "学生账号创建人名称")
    private String createName;
    @Schema(description = "学生账号修改人", example = "1")
    private Long updateUser;
    @Schema(description = "学生账号修改人名称")
    private String updateName;


    //查询school表 根据schoolId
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

}
