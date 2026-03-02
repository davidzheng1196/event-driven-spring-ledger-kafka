package com.example.ledger.aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Timed {

    String value() default "";

    long warnOverMs() default 200;
}