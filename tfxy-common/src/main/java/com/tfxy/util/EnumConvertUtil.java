package com.tfxy.util;

import java.util.Arrays;
import java.util.Optional;

/** 枚举转换工具类：String → Integer 枚举值 */
public class EnumConvertUtil {

    /**
     * 根据 String 内容获取枚举的 int 类型值
     * @param enumClass 枚举类（需实现 EnumValueDesc 接口）
     * @param input 输入的 String（可能是 desc、name、value 的字符串形式）
     * @return 枚举的 int 值；未匹配到返回 null（或抛异常，根据业务调整）
     */
    public static <T extends Enum<T> & EnumValueDesc> Integer getEnumValue(Class<T> enumClass, String input) {
        // 1. 输入为空，直接返回 null（避免空指针）
        if (input == null || input.trim().isEmpty()) {
            return null;
        }
        String trimInput = input.trim();

        // 2. 遍历枚举，匹配 desc、name 或 value 的字符串形式
        Optional<T> matchEnum = Arrays.stream(enumClass.getEnumConstants())
                .filter(enumConstant -> 
                        // 匹配中文描述（如 "普通义工" → VolunteerType.GENERAL）
                        enumConstant.getDesc().equals(trimInput) 
                        // 匹配枚举名（如 "GENERAL" → VolunteerType.GENERAL）
                        || enumConstant.name().equals(trimInput) 
                        // 匹配数字字符串（如 "0" → VolunteerType.GENERAL）
                        || String.valueOf(enumConstant.getValue()).equals(trimInput)
                )
                .findFirst();

        // 3. 匹配成功返回 int 值，失败返回 null（或抛异常）
        return matchEnum.map(EnumValueDesc::getValue).orElse(null);
    }
    /**
     * 重载方法：未匹配到抛出异常（适用于必填场景）
     */
    public static <T extends Enum<T> & EnumValueDesc> Integer getEnumValueOrThrow(Class<T> enumClass, String input) {
        Integer value = getEnumValue(enumClass, input);
        if (value == null) {
            throw new IllegalArgumentException(
                    String.format("输入「%s」未匹配到枚举 %s 的有效值（可选值：%s）",
                            input,
                            enumClass.getSimpleName(),
                            getValidOptions(enumClass)
                    )
            );
        }
        return value;
    }
    /**
     * 辅助方法：获取枚举的所有有效选项（用于异常提示）
     */
    private static <T extends Enum<T> & EnumValueDesc> String getValidOptions(Class<T> enumClass) {
        return Arrays.stream(enumClass.getEnumConstants())
                .map(enumConstant -> enumConstant.getDesc() + "(" + enumConstant.getValue() + ")")
                .reduce((a, b) -> a + "、" + b)
                .orElse("无");
    }
}