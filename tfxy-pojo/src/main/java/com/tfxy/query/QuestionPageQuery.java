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
@Schema(description = "义工问题信息查询参数")
public class QuestionPageQuery extends PageQuery {

    @Schema(description = "问题的义工id")
    private Long volunteerId;
    @Schema(description = "是否只查看自己的问题") //必须传
    private Boolean onlyMine = false;
}
