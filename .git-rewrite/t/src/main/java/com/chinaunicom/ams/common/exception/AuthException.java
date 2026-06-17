package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 数据校验异常类
 */
@NoArgsConstructor
public class AuthException extends RuntimeException {
    public AuthException(String message) {
        super(message);
    }

    public AuthException(String message, Throwable ex) {
        super(message, ex);
    }
}
