package com.tfxy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "新增学校DTO")
public class SchoolFromDTO {

    @ApiModelProperty(value = "学校名称")
    private String schoolName;

    @ApiModelProperty(value = "所在校区")
    private String campus;

    @ApiModelProperty(value = "学院名称")
    private String college;

    @ApiModelProperty(value = "辅导员名称")
    private String counselor;

    @ApiModelProperty(value = "学历层次，例如：本科、专科")
    private String education;

    @ApiModelProperty(value = "所在年级，例如：2023")
    private String grade;

    @ApiModelProperty(value = "所在班级，例如：计算机科学与技术05班")
    private String className;
}
