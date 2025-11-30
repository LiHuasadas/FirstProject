package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 日常义工表（招募人数大于50），与义工是一对一关系
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("general_volunteer")
@ApiModel(value="GeneralVolunteer对象", description="日常义工表（招募人数大于50），与义工是一对一关系")
public class GeneralVolunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "关联的义工的id")
    @TableId(value = "volunteer_id", type = IdType.AUTO)
    private Long volunteerId;

    @ApiModelProperty(value = "库存")
    private Integer stock;

    @ApiModelProperty(value = "开始时间")
    private LocalDateTime beginTime;

    @ApiModelProperty(value = "结束时间")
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
