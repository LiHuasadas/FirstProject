package com.tfxy.query;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.AccountsStatus;
import com.tfxy.enums.OrderStatus;
import com.tfxy.result.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "用户和义工查询参数")
public class OrderAndUserQuery extends PageQuery {

    @Schema(description = "义工id", example = "1")
    private Long volunteerId;

    @Schema(description = "姓名", example = "李四")
    private String name;
    @Schema(description = "性别", example = "女")
    private String sex;
    @Schema(description = "用户账号状态 0:禁用，1:启用", example = "1")
    private AccountsStatus userStatus;

    @Schema(description = "所在校区", example = "海淀校区")
    private String campus;
    @Schema(description = "学院名称", example = "计算机科学与技术学院")
    private String college;
    @Schema(description = "学历层次，例如：本科、专科", example = "本科")
    private String education;
    @Schema(description = "所在年级，例如：2023", example = "2023")
    private String grade;

    @Schema(description = "义工状态（0-未确认：1-已确认；2-已取消）", example = "1")
    private OrderStatus volunteerStatus;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "核销时间", example = "2025-12-06 10:00:00")
    private LocalDateTime useTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "取消时间", example = "2025-12-05 15:00:00")
    private LocalDateTime refundTime;


}
