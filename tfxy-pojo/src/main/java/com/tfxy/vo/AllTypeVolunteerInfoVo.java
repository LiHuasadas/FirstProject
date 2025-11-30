package com.tfxy.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@ApiModel(description = "所有类型义工信息VO")
public class AllTypeVolunteerInfoVo {

    @ApiModelProperty(value = "关联的义工的id")
    @TableId(value = "volunteer_id", type = IdType.AUTO)
    private Long volunteerId;

    @ApiModelProperty(value = "库存")
    private Integer stock;

    @ApiModelProperty(value = "秒杀义工开始时间")
    private LocalDateTime beginTime;

    @ApiModelProperty(value = "秒杀义工结束时间")
    private LocalDateTime endTime;

    @ApiModelProperty(value = "订单创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "订单更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "订单创建人")
    private Long createUser;

    @ApiModelProperty(value = "订单修改人")
    private Long updateUser;
}
