package com.swftcoin.swap.application.aspect;

import java.lang.annotation.*;

@Target(value = {ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SecurityNotice {


    /**
     * 是否打印入参，默认打印
     */
    boolean inputParam() default false;


}
