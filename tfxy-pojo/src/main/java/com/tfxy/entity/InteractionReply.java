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
 * 义工互动问题的回答或评论
 * </p>
 *
 * @author author
 * @since 2025-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("interaction_reply")
@Schema(name = "InteractionReply对象", description = "义工互动问题的回答或评论")
public class InteractionReply implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 互动问题的回答id
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "互动问题的回答id", example = "1")
    private Long id;

    /**
     * 互动问题问题id
     */
    @Schema(description = "互动问题问题id", example = "1001")
    private Long questionId;
    /**
     * 回复的上级回答id
     */
    @Schema(description = "回复的上级回答id", example = "2001")
    private Long answerId;
    /**
     * 回答者id
     */
    @Schema(description = "回答者id", example = "3001")
    private Long userId;
    /**
     * 回答内容
     */
    @Schema(description = "回答内容", example = "这个问题的答案是...")
    private String content;
    /**
     * 回复的目标用户id
     */
    @Schema(description = "回复的目标用户id", example = "4001")
    private Long targetUserId;
    /**
     * 回复的目标回复id
     */
    @Schema(description = "回复的目标回复id", example = "5001")
    private Long targetReplyId;
    /**
     * 评论数量
     */
    @Schema(description = "评论数量", example = "10")
    private Integer replyTimes;
    /**
     * 点赞数量
     */
    @Schema(description = "点赞数量", example = "25")
    private Integer likedTimes;
    /**
     * 是否被隐藏，默认false
     */
    @Schema(description = "是否被隐藏，默认false", example = "false")
    private Boolean hidden;
    /**
     * 是否匿名，默认false
     */
    @Schema(description = "是否匿名，默认false", example = "false")
    private Boolean anonymity;
    /**
     * 创建时间
     */
    @Schema(description = "创建时间", example = "2025-12-12 10:00:00")
    private LocalDateTime createTime;
    /**
     * 更新时间
     */
    @Schema(description = "更新时间", example = "2025-12-12 11:00:00")
    private LocalDateTime updateTime;
}
