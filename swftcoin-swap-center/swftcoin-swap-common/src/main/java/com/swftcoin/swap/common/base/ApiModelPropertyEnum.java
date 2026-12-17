package com.swftcoin.swap.common.base;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Description:枚举类字段属性的注解
 * @Author: xiaozheng.wang
 * @Company: swft.pro
 * @Date: 2021年08月03日11:32:07
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiModelPropertyEnum {

    /**
     * 枚举类对象
     *
     * @return
     */
    Class<? extends BaseEnum> value();

    String example() default "";

    boolean required() default true;

    String dataType() default "";

    String enumDesc() default "";

}