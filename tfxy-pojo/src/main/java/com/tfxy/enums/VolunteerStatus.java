package com.tfxy.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum VolunteerStatus {
    //枚举
    PUT_ON_SHELF(1,"上架"),
    REMOVE_FROM_SHELF(2,"下架"),
    EXPIRE(3,"过期")
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String desc;

    VolunteerStatus(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }
}
