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
@Schema(description = "义工问题班级信息VO")
public class QuestionAdminVO {

    /**
     * 主键，互动问题的id
     */
    private Long id;

    @Schema(description = "义工创建人名称")
    private String volunteerCreateName;

    @Schema(description = "互动问题的标题")
    private String title;

    @Schema(description = "问题描述信息", example = "我想了解本次活动的具体流程安排")
    private String description;

    @Schema(description = "问题的义工名称")
    private String volunteerName;

    @Schema(description = "提问用户名称")
    private String userName;

    @Schema(description = "问题下的回答数量")
    private Integer answerTimes;

    @Schema(description = "提问时间")
    private LocalDateTime createTime;

    @Schema(description = "是否匿名，默认false")
    private Boolean anonymity;

    @Schema(description = "提问用户id")
    private Long userId;

    @Schema(description = "提问用户头像")
    private String userImages;

    @Schema(description = "是否已经查看")
    private Integer status;

}
