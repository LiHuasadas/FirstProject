package com.tfxy.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "义工问题信息VO")
public class QuestionVO {

    /**
     * 主键，互动问题的id
     */
    private Long id;
    /**
     * 互动问题的标题
     */
    @Schema(description = "互动问题的标题")
    private String title;
    /**
     * 问题下的回答数量
     */
    @Schema(description = "问题下的回答数量")
    private Integer answerTimes;
    /**
     * 提问时间
     */
    @Schema(description = "提问时间")
    private LocalDateTime createTime;
    /**
     * 是否匿名，默认false
     */
    @Schema(description = "是否匿名，默认false")
    private Boolean anonymity;
    /**
     * 提问用户id
     */
    @Schema(description = "提问用户id")
    private Long userId;
    /**
     * 提问用户名称
     */
    @Schema(description = "提问用户名称")
    private String userName;
    /**
     * 提问用户头像
     */
    @Schema(description = "提问用户头像")
    private String userImages;
    /**
     * 最新的一个回答的内容
     */
    @Schema(description = "最新的一个回答的内容")
    private String latestReplyContent;
    /**
     * 最新一个回答的用户名称
     */
    @Schema(description = "最新一个回答的用户名称")
    private String latestReplyUser;

    @Schema(description = "问题描述信息", example = "我想了解本次活动的具体流程安排")
    private String description;

    @Schema(description = "义工标题信息")
    private String VolunteerName;
    @Schema(description = "义工创建人")
    private String VolunteerCreateName;


}
