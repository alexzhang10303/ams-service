package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 数据校验异常类
 */
@NoArgsConstructor
public class AuthTimeoutException extends RuntimeException {
    public AuthTimeoutException(String message) {
        super(message);
    }

    public AuthTimeoutException(String message, Throwable ex) {
        super(message, ex);
    }
}
