package com.tfxy.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增评论的DTO")
public class ReplyDTO {


    @Schema(description = "互动问题问题id", example = "1001")
    private Long questionId;

    @Schema(description = "回答内容", example = "这个问题的答案是...")
    private String content;

    @Schema(description = "是否匿名，默认false", example = "false")
    private Boolean anonymity;

    @Schema(description = "回复的上级回答id", example = "2001")
    private Long answerId;

    @Schema(description = "回复的目标回复id", example = "5001")
    private Long targetReplyId;

    @Schema(description = "回复的目标用户id", example = "4001")
    private Long targetUserId;


    @Schema(description = "是否是学生提交", example = "false")
    private Boolean isStudent = false;

}
