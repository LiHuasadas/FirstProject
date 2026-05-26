package com.tfxy.enums;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum OrderStatus {
    //枚举
    UNCONFIRMED(0,"未确认"),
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

    // 可以添加一个静态方法用于根据value获取枚举
    public static OrderStatus of(int value) {
        for (OrderStatus Status : OrderStatus.values()) {
            if (Status.value == value) {
                return Status;
            }
        }
        throw new IllegalArgumentException("未知的志愿者状态值: " + value);
    }
}
