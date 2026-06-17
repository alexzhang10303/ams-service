package com.chinaunicom.ams.common.annotation;

import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.constraint.DateTimeConstraintValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 自定义注解, 使用该注解标注的字段, 表示必须是有效的身份证有效期
 *
 * @author：Caozhitong. Created in 2019-03-01 09:10:29
 */
@Documented
@Constraint(
        validatedBy = {DateTimeConstraintValidator.class}
)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
public @interface DateTime {

    /**
     * 默认提示的Message
     *
     * @return
     */
    String message() default "";

    /**
     * 允许的格式
     *
     * @return
     */
    DatetimePattern pattern() default DatetimePattern.CHINA_FORMAT_DAY1;


    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
