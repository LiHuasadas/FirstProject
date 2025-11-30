package com.tfxy.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.tfxy.enums.VolunteerStatus;
import com.tfxy.enums.VolunteerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@ApiModel(description = "义工页面视图实体VO")
public class VolunteerVO {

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



    //义工详细信息//编辑时回显表单
    private AllTypeVolunteerInfoVo allTypeVolunteerInfoVo;

}
