package com.swftcoin.swap.application.aspect;

import java.lang.annotation.*;

@Target(value = {ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SwapLimitCountry {


    /**
     * 自定义限制的国家编号,将不采取默认
     */
    String countryCode() default "";


}
