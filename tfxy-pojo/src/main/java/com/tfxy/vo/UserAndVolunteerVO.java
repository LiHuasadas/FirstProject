package com.tfxy.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.OrderStatus;
import com.tfxy.enums.VolunteerType;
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
@Schema(description = "义工页面视图实体VO")
public class UserAndVolunteerVO {

    @Schema(description = "订单id", example = "1")
    private Long OrderId;
    @Schema(description = "义工状态（0-未确认：1-已确认；2-已取消）", example = "1")
    private Integer status;
    @Schema(description = "报名时间", example = "2025-12-01 09:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    @Schema(description = "报名人", example = "1")
    private Long createUser;
    @Schema(description = "核销时间", example = "2025-12-06 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime useTime;
    @Schema(description = "取消时间", example = "2025-12-05 15:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime refundTime;
    @Schema(description = "更新时间", example = "2025-12-01 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;
    @Schema(description = "修改人", example = "1")
    private Long updateUser;

    @Schema(description = "义工id", example = "1")
    private Long id;
    @Schema(description = "义工标题", example = "社区环保公益活动")
    private String title;
    @Schema(description = "义工图片")
    private String volunteerImages;
    @Schema(description = "内容描述", example = "本次活动主要负责社区垃圾分类宣传、绿化带清理及环保知识普及")
    private String subTitle;
    @Schema(description = "本次义工获取的服务时长", example = "4")
    private Integer volunteerValue;
    @Schema(description = "义工类型（0-日常义工；1-热门义工）", example = "1")
    private VolunteerType type;
}
