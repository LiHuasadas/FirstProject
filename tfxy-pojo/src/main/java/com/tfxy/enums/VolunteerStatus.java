package com.tfxy.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import com.tfxy.util.EnumValueDesc;
import lombok.Getter;

@Getter
public enum VolunteerStatus implements EnumValueDesc {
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

    // 可以添加一个静态方法用于根据value获取枚举
    public static VolunteerStatus of(int value) {
        for (VolunteerStatus status : VolunteerStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知的志愿者状态值: " + value);
    }
}
