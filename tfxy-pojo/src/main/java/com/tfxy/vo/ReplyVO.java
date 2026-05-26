package com.tfxy.vo;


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
@Schema(description = "义工评论回答信息VO")
public class ReplyVO {

    @Schema(description = "问题的id")
    private Long id;
    @Schema(description = "回答的内容")
    private String content;
    @Schema(description = "被评论的id")
    private Long answerId;
    @Schema(description = "是否匿名")
    private Boolean anonymity;
    @Schema(description = "回答者id")
    private Long userId;
    @Schema(description = "回答者昵称")
    private String userName;
    @Schema(description = "回答者头像")
    private String userImages;
    @Schema(description = "回答时间")
    private LocalDateTime createTime;
    @Schema(description = "被评论的用户昵称")
    private String targetUserName;
    @Schema(description = "回答下的评论数量")
    private Integer replyTimes;
    @Schema(description = "回答下的点赞数量")
    private Integer likedTimes;
    @Schema(description = "是否被隐藏")
    private Boolean hidden;
}
