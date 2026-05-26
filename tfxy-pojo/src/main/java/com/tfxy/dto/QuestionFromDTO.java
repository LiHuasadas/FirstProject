package com.tfxy.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增问题的DTO")
public class QuestionFromDTO {

    @Schema(description = "问题id")
    private Long id;

    @Schema(description = "问题的义工id")
    private Long volunteerId;

    @Schema(description = "问题标题")
    private String title;

    @Schema(description = "问题描述")
    private String description;

    @Schema(description = "是否匿名")
    private Boolean anonymity;
}
