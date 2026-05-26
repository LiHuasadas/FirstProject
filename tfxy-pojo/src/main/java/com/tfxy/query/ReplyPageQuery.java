package com.tfxy.query;


import com.tfxy.result.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "评论回答信息查询参数")
public class ReplyPageQuery extends PageQuery {
    @Schema(description = "评论的id")
    private Long answerId;
    @Schema(description = "问题的id")
    private Long questionId;
    @Schema(description = "标记是否是管理员查询", example = "false")
    private Boolean isAdmin = false;
}
