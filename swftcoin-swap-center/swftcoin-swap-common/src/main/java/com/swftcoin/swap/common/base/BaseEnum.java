package com.swftcoin.swap.common.base;


import java.util.Objects;

/**
 * @Description: 基础枚举
 * @Author: xiaozheng.wang
 * @Company: swft.pro
 * @Date: 2021年08月03日11:31:50
 */
public interface BaseEnum {

    /**
     * 获取枚举类的值
     *
     * @return Object
     */
    Object getValue();

    /**
     * 获取枚举类的说明
     *
     * @return String
     */
    String getDesc();

    /**
     * 比较参数是否与枚举类的value相同
     *
     * @param value
     * @return boolean
     */
    default boolean equalsValue(Object value) {
        return Objects.equals(getValue(), value);
    }

    /**
     * 比较枚举类是否相同
     *
     * @param baseEnum
     * @return boolean
     */
    default boolean equals(BaseEnum baseEnum) {
        return Objects.equals(getValue(), baseEnum.getValue()) && Objects.equals(getDesc(), baseEnum.getDesc());
    }

    /**
     * @Description:返回枚举类的说明
     * @Date: 2020/11/7 16:54
     */
    static String getInfo(Class<? extends BaseEnum> clazz) {
        BaseEnum[] enums = clazz.getEnumConstants();
        String enumStr = " [ ";
        for (BaseEnum e : enums) {
            enumStr = enumStr + e.getValue() + " - " + e.getDesc()+"；";
        }
        enumStr = enumStr + "]";
        return enumStr;
    }


}