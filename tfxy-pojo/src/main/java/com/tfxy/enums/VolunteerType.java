package com.tfxy.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import com.tfxy.util.EnumValueDesc;
import lombok.Getter;

@Getter
public enum VolunteerType implements EnumValueDesc {
    //枚举
    GENERAL(0,"普通义工"),
    FLASH_SALE(1,"热门义工")
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String desc;

    VolunteerType(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    // 可以添加一个静态方法用于根据value获取枚举
    public static VolunteerType of(int value) {
        for (VolunteerType Type : VolunteerType.values()) {
            if (Type.value == value) {
                return Type;
            }
        }
        throw new IllegalArgumentException("未知的志愿者状态值: " + value);
    }
}
