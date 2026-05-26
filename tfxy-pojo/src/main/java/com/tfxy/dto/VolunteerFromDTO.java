package com.tfxy.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.VolunteerType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "新增义工DTO")
public class VolunteerFromDTO {

    @Schema(description = "主键", example = "1")
    private Long id;
    @Schema(description = "义工标题", example = "社区环保公益活动")
    private String title;
    @Schema(description = "义工图片", example = "https://example.com/images/volunteer/eco1.jpg,https://example.com/images/volunteer/eco2.jpg")
    private String volunteerImages;
    @Schema(description = "内容描述", example = "本次活动主要负责社区垃圾分类宣传、绿化带清理及环保知识普及")
    private String subTitle;
    @Schema(description = "招募时间段", example = "周六上午9:00-11:30，周日下午14:00-17:00")
    private String rules;
    @Schema(description = "义工进行时间", example = "2025-12-06 09:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime rulesBegintime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "义工结束时间", example = "2025-12-20 17:00")
    private LocalDateTime rulesEndtime;
    @Schema(description = "本次义工获取的服务时长", example = "4")
    private Integer volunteerValue;
    @Schema(description = "义工类型（0-日常义工；1-热门义工）", example = "1")
    private VolunteerType type;

    //义工详细信息
    @Schema(description = "义工详细信息")
    private AllTypeVolunteerInfoDTO allTypeVolunteerDTO;

}