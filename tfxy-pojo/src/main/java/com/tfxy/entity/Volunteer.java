package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.tfxy.enums.VolunteerStatus;
import com.tfxy.enums.VolunteerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("volunteer")
@ApiModel(value="Volunteer对象", description="")
public class Volunteer implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "义工标题")
    private String title;

    @ApiModelProperty(value = "义工图片")
    private String volunteerImages;

    @ApiModelProperty(value = "内容描述")
    private String subTitle;

    @ApiModelProperty(value = "招募时间段")
    private String rules;

    @ApiModelProperty(value = "义工进行时间")
    private LocalDateTime rulesBegintime;

    @ApiModelProperty(value = "义工结束时间")
    private LocalDateTime rulesEndtime;

    @ApiModelProperty(value = "本次义工获取的服务时长")
    private Long volunteerValue;

    @ApiModelProperty(value = "0,日常义工；1,秒杀义工")
    private VolunteerType type;

    @ApiModelProperty(value = "1,上架; 2,下架; 3,过期")
    private VolunteerStatus status;

    @ApiModelProperty(value = "义工创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "义工更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "义工创始人")
    private Long createUser;

    @ApiModelProperty(value = "义工修改人")
    private Long updateUser;


}
