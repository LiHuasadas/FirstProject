package com.tfxy.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * <p>
 * 义工的互动提问的问题表
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("interaction_question")
@Schema(name = "InteractionQuestion对象", description = "义工的互动提问的问题表")
public class InteractionQuestion implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键，互动问题的id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键，互动问题的id", example = "1")
    private Long id;
    /**
     * 互动问题的标题
     */
    @Schema(description = "互动问题的标题", example = "关于活动安排的疑问")
    private String title;
    /**
     * 问题描述信息
     */
    @Schema(description = "问题描述信息", example = "我想了解本次活动的具体流程安排")
    private String description;
    /**
     * 所属义工id
     */
    @Schema(description = "所属义工id", example = "1001")
    private Long volunteerId;
    /**
     * 提问用户id
     */
    @Schema(description = "提问用户id", example = "2001")
    private Long userId;
    /**
     * 最新的一个回答的id
     */
    @Schema(description = "最新的一个回答的id", example = "3001")
    private Long latestAnswerId;
    /**
     * 问题下的回答数量
     */
    @Schema(description = "问题下的回答数量", example = "5")
    private Integer answerTimes;
    /**
     * 是否匿名，默认false
     */
    @Schema(description = "是否匿名，默认false", example = "false")
    private Boolean anonymity;
    /**
     * 是否被隐藏，默认false
     */
    @Schema(description = "是否被隐藏，默认false", example = "false")
    private Boolean hidden;
    /**
     * 管理端问题状态：0-未查看，1-已查看
     */
    @Schema(description = "管理端问题状态：0-未查看，1-已查看", example = "0")
    private Integer status;
    /**
     * 提问时间
     */
    @Schema(description = "提问时间", example = "2025-12-12 10:00:00")
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    @Schema(description = "更新时间", example = "2025-12-12 11:00:00")
    private LocalDateTime updateTime;
}
