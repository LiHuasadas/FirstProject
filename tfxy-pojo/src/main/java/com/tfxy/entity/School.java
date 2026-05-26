package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("school")
@Schema(name = "School对象", description = "学校班级信息")
public class School implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键", example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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

    @Schema(description = "学校信息创建时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "学校信息更新时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "学校信息创建人", example = "1")
    private Long createUser;

    @Schema(description = "学校信息修改人", example = "1")
    private Long updateUser;

}