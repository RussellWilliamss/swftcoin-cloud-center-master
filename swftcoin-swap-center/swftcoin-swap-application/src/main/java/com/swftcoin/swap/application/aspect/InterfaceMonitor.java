package com.swftcoin.swap.application.aspect;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface InterfaceMonitor {


    boolean recordCorrect() default true;

}
