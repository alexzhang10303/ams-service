package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 事务异常类, 自定义用于回滚事务的异常类
 */
@NoArgsConstructor
public class TransactionException extends RuntimeException {

    public TransactionException(Throwable ex) {
        super(ex);
    }

    public TransactionException(String message) {
        super(message);
    }

    public TransactionException(String message, Throwable ex) {
        super(message, ex);
    }
}
