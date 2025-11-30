package com.tfxy.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 数据概览
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessDataVO2 implements Serializable {


    /**
     * 查询tb_volunteer_order表
     */
    private Long volunteerId;//义工id
    private Integer status;//义工状态
    private LocalDateTime createOrder;//下单时间
    private LocalDateTime useTime;//核销时间
    private LocalDateTime refundTime;//取消时间
    private Long studentId;//学生i

    /**
     * 查询student表
     */
    private Long id;
    private String name;//学生姓名
    private String sex;//性别
    private String idNumber;//学号
    private String campus;//所在校区
    private String college;//学院名称
    private String counselor;//辅导员名称
    private String education;//学历层次
    private String className;//所在班级
    private String grade;//所在年级




}
