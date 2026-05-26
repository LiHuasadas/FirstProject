package com.tfxy.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.result.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "义工问题信息查询参数")
public class QuestionAdminPageQuery extends PageQuery {

    @Schema(description = "问题的义工标题名称")
    private String volunteerTitle;
    @Schema(description = "管理端问题状态：0-未查看，1-已查看", example = "0")
    private Integer status;


    @Schema(description = "提问时间MIN", example = "2025-12-12 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime beginTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "提问时间MAX", example = "2025-12-12 10:00:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;
}
