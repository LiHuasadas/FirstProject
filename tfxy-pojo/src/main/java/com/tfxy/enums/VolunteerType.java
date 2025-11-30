package com.tfxy.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum VolunteerType {
    //枚举
    GENERAL(0,"普通义工"),
    FLASH_SALE(1,"限时义工")
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String desc;

    VolunteerType(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }
}
