package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 *
 */
@NoArgsConstructor
public class ParamTypeException extends Exception {

    public ParamTypeException(Throwable ex) {
        super(ex);
    }

    public ParamTypeException(String message) {
        super(message);
    }

    public ParamTypeException(String message, Throwable ex) {
        super(message, ex);
    }
}
