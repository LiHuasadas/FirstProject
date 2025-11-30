package com.tfxy.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.tfxy.enums.VolunteerType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@ApiModel(description = "新增义工DTO")
public class VolunteerFromDTO {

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

    //义工详细信息
    private AllTypeVolunteerInfoDTO allTypeVolunteerDTO;

}
