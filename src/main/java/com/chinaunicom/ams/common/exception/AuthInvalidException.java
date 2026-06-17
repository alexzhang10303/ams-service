package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 数据校验异常类
 */
@NoArgsConstructor
public class AuthInvalidException extends RuntimeException {
    public AuthInvalidException(String message) {
        super(message);
    }

    public AuthInvalidException(String message, Throwable ex) {
        super(message, ex);
    }
}
