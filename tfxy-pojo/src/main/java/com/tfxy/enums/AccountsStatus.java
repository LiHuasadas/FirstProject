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
}
