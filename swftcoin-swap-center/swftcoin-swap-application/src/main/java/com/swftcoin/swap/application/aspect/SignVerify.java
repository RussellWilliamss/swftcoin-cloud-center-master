package com.swftcoin.swap.application.aspect;

import java.lang.annotation.*;

@Target(value = {ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SignVerify {


    /**
     * 验证方式
     */
    int verifyCode() default 1;

}
