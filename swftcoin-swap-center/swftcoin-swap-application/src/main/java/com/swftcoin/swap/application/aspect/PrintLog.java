package com.swftcoin.swap.application.aspect;

import java.lang.annotation.*;

@Target(value = {ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface PrintLog {


    /**
     * 是否打印入参，默认打印
     */
    boolean inputParam() default false;

    /**
     * 是否打印出参，默认为打印，当出参有大量数据时，建议将值改为false；
     */
    boolean outputParam() default false;

    /**
     * 是否打印异常，默认为false，防止异常数据多时
     */
    boolean putError() default true;

    boolean saveRecord() default false;

    boolean isDebugPrint() default false;

}
