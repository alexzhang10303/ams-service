package com.chinaunicom.ams.common.annotation;

import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 自定义注解, 定义Base64ByteData的repeatable属性
 * <p>
 * 一定要和Base64ByteData配套使用
 *
 * @author：Caozhitong. Created in 2019-03-01 09:10:45
 */
@Documented
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Base64ByteDatas {

    /**
     * 当前方法是必须的
     *
     * @return
     */
    Base64ByteData[] value();

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
