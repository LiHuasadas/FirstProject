package com.tfxy.query;

import com.tfxy.result.PageQuery;
import com.tfxy.result.PageResult;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
@EqualsAndHashCode(callSuper = true)//生成 equals() 和 hashCode() 方法时，包含父类的属性和方法逻辑
@Data
@Builder
@ApiModel(description = "义工查询参数")
public class VolunteerQuery extends PageQuery {

    @ApiModelProperty(value = "义工标题")
    private String title;//模糊查询

    @ApiModelProperty(value = "义工进行时间")
    private LocalDateTime rulesBegintime;

    @ApiModelProperty(value = "义工结束时间")
    private LocalDateTime rulesEndtime;

    @ApiModelProperty(value = "本次义工获取的服务时长")
    private Long volunteerValue;//范围查询

    @ApiModelProperty(value = "0,日常义工；1,秒杀义工")
    private Integer type;

    @ApiModelProperty(value = "1,上架; 2,下架; 3,过期")
    private Integer status;

}
