package com.tfxy.annotation;


import com.tfxy.enumeration.OperationType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解，用于标识某个方法需要进行 公共字段的 自动填充功能
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)

public @interface AutoFill {

    //数据库的操作类型，UPDATE,INSERT
    OperationType value();

}
