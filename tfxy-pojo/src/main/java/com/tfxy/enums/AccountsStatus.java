package com.tfxy.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;


/**
 * 管理员状态枚举
 */
@Getter
public enum AccountsStatus {
    //枚举
    ENABLE(0,"禁用"),
    DISABLE(1,"启用")
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String desc;

    AccountsStatus(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    // 可以添加一个静态方法用于根据value获取枚举
    public static AccountsStatus of(int value) {
        for (AccountsStatus Status : AccountsStatus.values()) {
            if (Status.value == value) {
                return Status;
            }
        }
        throw new IllegalArgumentException("未知的志愿者状态值: " + value);
    }
}
