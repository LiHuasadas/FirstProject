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
public class BusinessDataVO implements Serializable {

    /**
     * 查询volunteer表
     */
   private Long id;//义工id
   private Long createUser;//创建人id
   private String createName;//创建人名称

   @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
   private LocalDateTime createTime;//创建时间
   private String title;//义工标题
   private VolunteerType type;//义工类型



}
