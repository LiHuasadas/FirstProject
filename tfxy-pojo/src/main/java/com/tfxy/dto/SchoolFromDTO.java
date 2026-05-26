package com.tfxy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增学校DTO")
public class SchoolFromDTO {

    @Schema(description = "学校id", example = "1")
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
}