package com.yourcompany.project.common.annotation;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogAnnotation {

    String module() default "";

    String operation() default "";

    boolean logParams() default true;

    boolean logResult() default false;

    boolean logException() default true;

    String description() default "";
}
