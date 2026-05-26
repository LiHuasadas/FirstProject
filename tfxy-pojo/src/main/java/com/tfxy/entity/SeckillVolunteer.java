package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 秒杀义工表，与义工是一对一关系
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("seckill_volunteer")
@Schema(name = "seckill_volunteer对象", description = "限额义工表（招募人数小于20）")
public class SeckillVolunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "关联的义工的id", example = "1")
    @TableId(value = "volunteer_id", type = IdType.INPUT)
    private Long volunteerId;

    @Schema(description = "剩余名额", example = "100")
    private Integer stock;

    @Schema(description = "开始时间", example = "2025-12-01 09:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime beginTime;

    @Schema(description = "结束时间", example = "2025-12-31 18:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    @Schema(description = "订单创建时间", example = "2025-11-30 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @Schema(description = "订单更新时间", example = "2025-11-30 11:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    @Schema(description = "订单创建人", example = "1")
    private Long createUser;

    @Schema(description = "订单修改人", example = "1")
    private Long updateUser;

}
