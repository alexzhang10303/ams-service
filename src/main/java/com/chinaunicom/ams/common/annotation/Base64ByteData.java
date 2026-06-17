package com.chinaunicom.ams.common.annotation;

import com.chinaunicom.ams.common.constant.FileSizeUnit;
import com.chinaunicom.ams.common.constraint.Base64ByteConstraintValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

/**
 * 自定义注解, 使用该注解标注的字段, 值必须是BASE64加密的字段
 */
@Documented
@Constraint(
        validatedBy = {Base64ByteConstraintValidator.class}
)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(com.chinaunicom.ams.common.annotation.Base64ByteDatas.class)
public @interface Base64ByteData {

    /**
     * 默认提示的Message
     *
     * @return
     */
    String message() default "";

    /**
     * 是否验证base64
     *
     * @return
     */
    boolean base64Valid() default true;

    /**
     * 是否验证数据内容长度
     *
     * @return
     */
    boolean dataLenValid() default false;

    /**
     * dataLenValid验证长度时候的限制大小
     *
     * @return
     */
    long limitSize() default 0;

    /**
     * dataLenValid验证长度时候的限制大小单位
     *
     * @return
     */
    FileSizeUnit limitUnit() default FileSizeUnit.MB;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
