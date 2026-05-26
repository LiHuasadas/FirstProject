package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.VolunteerStatus;
import com.tfxy.enums.VolunteerType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("volunteer")
@Schema(name = "Volunteer对象", description = "义工信息表")
public class Volunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键", example = "1")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "义工标题", example = "社区环保公益活动")
    private String title;

    @Schema(description = "义工图片", example = "https://example.com/images/volunteer/eco1.jpg,https://example.com/images/volunteer/eco2.jpg")
    private String volunteerImages;

    @Schema(description = "内容描述", example = "本次活动主要负责社区垃圾分类宣传、绿化带清理及环保知识普及")
    private String subTitle;

    @Schema(description = "招募时间段", example = "每周六上午9:00-11:30，周日下午14:00-17:00")
    private String rules;

    @Schema(description = "义工进行时间", example = "2025-12-06 09:00:00")
    private LocalDateTime rulesBegintime;

    @Schema(description = "义工结束时间", example = "2025-12-20 17:00:00")
    private LocalDateTime rulesEndtime;

    @Schema(description = "本次义工获取的服务时长", example = "4")
    private Integer volunteerValue;

    @Schema(description = "义工类型（0-日常义工；1-热门义工）", example = "1")
    private VolunteerType type;

    @Schema(description = "义工状态（1-上架；2-下架；3-过期）", example = "1")
    private VolunteerStatus status;

    @Schema(description = "义工创建时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "义工更新时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "义工创始人", example = "1")
    private Long createUser;

    @Schema(description = "义工修改人", example = "1")
    private Long updateUser;

}