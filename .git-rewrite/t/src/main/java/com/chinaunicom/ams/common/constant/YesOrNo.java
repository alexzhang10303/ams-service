package com.chinaunicom.ams.common.constant;

/**
 * @author: Caozhitong
 * @sice: Created by 2020-03-16 下午 5:03
 * @version: 1.0.0
 */
public enum YesOrNo {
    /**
     * 是
     */
    Yes(1),

    /**
     * 否
     */
    No(0);

    private Integer type;

    YesOrNo(int type) {
        this.type = type;
    }

    public Integer type() {
        return type;
    }
}
