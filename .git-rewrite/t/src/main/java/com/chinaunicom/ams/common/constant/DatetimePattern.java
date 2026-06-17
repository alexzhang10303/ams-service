package com.chinaunicom.ams.common.constant;

/**
 * Function: 日期时间格式
 *
 * @author: Caozhitong
 * @sice: Created by 2019-06-18 下午 4:40
 * @version: 1.0.0
 */
public enum DatetimePattern {

    CHINA_FORMAT_YEAR1("yyyy"),
    CHINA_FORMAT_DAY1("yyyy-MM-dd"),
    CHINA_FORMAT_DAY2("yyyyMMdd"),
    CHINA_FORMAT_DAY3("yyyy/MM/dd"),
    CHINA_FORMAT_DATETIME1("yyyy-MM-dd HH:mm:ss"),
    CHINA_FORMAT_DATETIME2("yyyyMMdd HH:mm:ss"),
    CHINA_FORMAT_DATETIME3("yyyy/MM/dd HH:mm:ss"),
    CHINA_FORMAT_DATETIME4("yyyyMMddHHmmssSSS"),
    CHINA_FORMAT_DATETIME5("yyyyMMddHHmmss"),
    CHINA_FORMAT_TIME1("HH:mm:ss"),
    CHINA_FORMAT_TIME2("HH:mm:ss.SSS"),
    CHINA_FORMAT_YEARMONTH1("yyyy-MM"),
    CHINA_FORMAT_YEARMONTH2("yyyyMM"),
    CHINA_FORMAT_YEARMONTH3("yyyy/MM");

    private String pattern;

    DatetimePattern(String pattern) {
        this.pattern = pattern;
    }

    public String pattern() {
        return pattern;
    }
}
