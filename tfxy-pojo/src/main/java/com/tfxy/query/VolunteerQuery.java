package com.tfxy.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.result.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "义工查询参数")
public class VolunteerQuery extends PageQuery {

    @Schema(description = "义工标题（模糊查询）", example = "环保")
    private String title;

    @Schema(description = "用户id", example = "1")
    private Long userId;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "义工进行时间", example = "2025-12-06 09:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime rulesBegintime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "义工结束时间", example = "2025-12-20 17:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime rulesEndtime;

    @Schema(description = "本次义工获取的服务时长（范围查询）", example = "4")
    private Integer volunteerValue;

    @Schema(description = "义工类型（0-日常义工；1-秒杀义工）", example = "1")
    private Integer type;

    @Schema(description = "义工状态（1-上架；2-下架；3-过期）", example = "1")
    private Integer status;

    @Schema(description = "义工发布者姓名", example = "1")
    private String createName;
}