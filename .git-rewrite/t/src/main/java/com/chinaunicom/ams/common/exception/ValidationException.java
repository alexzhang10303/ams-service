package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 数据校验异常类
 */
@NoArgsConstructor
public class ValidationException extends RuntimeException {

    public ValidationException(Throwable ex) {
        super(ex);
    }

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable ex) {
        super(message, ex);
    }
}
