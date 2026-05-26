package com.tfxy.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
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
@Schema(description = "所有类型义工信息VO")
public class AllTypeVolunteerInfoVo {

    @Schema(description = "关联的义工的id", example = "1")
    private Long volunteerId;

    @Schema(description = "库存", example = "50")
    private Integer stock;

    @Schema(description = "秒杀义工开始时间", example = "2025-12-06 09:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime beginTime;

    @Schema(description = "秒杀义工结束时间", example = "2025-12-06 11:30")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    @Schema(description = "订单创建时间", example = "2025-11-30 10:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "订单更新时间", example = "2025-11-30 11:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "订单创建人", example = "1")
    private Long createUser;

    @Schema(description = "订单修改人", example = "1")
    private Long updateUser;
}