package com.tfxy.enums;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum OrderStatus {
    //枚举
    COMPLETE(1,"确认"),
    UNFINISHED(2,"取消"),
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String desc;

    OrderStatus(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }
}
