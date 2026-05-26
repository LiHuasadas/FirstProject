package com.tfxy.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.tfxy.enums.VolunteerType;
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

    /**根据volunteerId
     * 查询volunteer_order表
     */
    private Long volunteerId;//义工id
    private Integer status;//义工状态
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createOrder;//下单时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime useTime;//核销时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime refundTime;//取消时间
    private Long userId;//用户id

    /**根据userId
     * 查询user表
     */
    private Long id;
    private String name;//学生姓名
    private String sex;//性别
    private String idNumber;//学号
    /**根据idNumber
     * 查询userSchool表
     */
    private Long schoolId;
    /**根据schoolId
     * 获取school表
     */
    private String campus;//所在校区
    private String college;//学院名称
    private String counselor;//辅导员名称
    private String education;//学历层次
    private String className;//所在班级
    private String grade;//所在年级

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;//创建时间
    private String title;//义工标题
    private VolunteerType type;//义工类型

    private Long createUser;//创建人id
    private String createName;//创建人名称
}
