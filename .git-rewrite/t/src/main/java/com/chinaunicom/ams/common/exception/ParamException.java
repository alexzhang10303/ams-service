package com.chinaunicom.ams.common.exception;

import lombok.NoArgsConstructor;

/**
 * 校验参数空异常
 */
@NoArgsConstructor
public class ParamException extends Exception {

    public ParamException(Throwable ex) {
        super(ex);
    }

    public ParamException(String message) {
        super(message);
    }

    public ParamException(String message, Throwable ex) {
        super(message, ex);
    }

    public ParamException(int errorIndex) {
        super("checkParms缺少第[" + errorIndex + "]个必要的参数");
    }

}
