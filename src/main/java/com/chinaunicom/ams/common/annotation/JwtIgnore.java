package com.chinaunicom.ams.common.annotation;

import java.lang.annotation.*;

/**
 * Jwt忽略注解
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-11 下午 9:08
 * @version: 1.0.0
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface JwtIgnore {
}
