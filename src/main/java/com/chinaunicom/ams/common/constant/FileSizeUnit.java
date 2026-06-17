package com.chinaunicom.ams.common.constant;

/**
 * Function: 文件大小单位
 *
 * @author: Caozhitong
 * @sice: Created by 2019-06-18 下午 5:02
 * @see org.springframework.util.unit.DataUnit
 * @version: 1.0.0
 */
public enum FileSizeUnit {
    // TB与BIT的换算关系
    TB(8796093022208L),
    // GB与BIT的换算关系
    GB(8589934592L),
    // MB与BIT的换算关系
    MB(8388608L),
    // KB与BIT的换算关系
    KB(8192L),
    // BYTES与BIT的换算关系
    B(8L);

    private Long value;

    FileSizeUnit(Long value) {
        this.value = value;
    }

    public Long value() {
        return value;
    }
}
