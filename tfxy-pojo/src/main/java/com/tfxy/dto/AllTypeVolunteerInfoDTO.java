package com.tfxy.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@ApiModel(description = "所有类型义工DTO")
public class AllTypeVolunteerInfoDTO {

    @ApiModelProperty(value = "关联的义工的id")
    @TableId(value = "volunteer_id", type = IdType.AUTO)
    private Long volunteerId;

    @ApiModelProperty(value = "库存")
    private Integer stock;

    @ApiModelProperty(value = "开始时间")
    private LocalDateTime beginTime;

    @ApiModelProperty(value = "结束时间")
    private LocalDateTime endTime;
}
