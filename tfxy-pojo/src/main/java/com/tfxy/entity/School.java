package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 学校信息
 * </p>
 *
 * @author author
 * @since 2025-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("school")
@ApiModel(value="School对象", description="学校信息")
public class School implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "学校名称")
    private String schoolName;

    @ApiModelProperty(value = "所在校区")
    private String campus;

    @ApiModelProperty(value = "学院名称")
    private String college;

    @ApiModelProperty(value = "辅导员名称")
    private String counselor;

    @ApiModelProperty(value = "学历层次，例如：本科、专科")
    private String education;

    @ApiModelProperty(value = "所在年级，例如：2023")
    private String grade;

    @ApiModelProperty(value = "所在班级，例如：计算机科学与技术05班")
    private String className;

    @ApiModelProperty(value = "学校信息创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "学校信息更新时间")
    private LocalDateTime updateTime;

    @ApiModelProperty(value = "学校信息创建人")
    private Long createUser;

    @ApiModelProperty(value = "学校信息修改人")
    private Long updateUser;


}
