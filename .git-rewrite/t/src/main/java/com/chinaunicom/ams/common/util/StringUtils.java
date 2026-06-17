package com.chinaunicom.ams.common.util;

import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class StringUtils {

    /**
     * url通过UTF8 编码
     *
     * @param url
     * @return
     */
    public static String urlEnodeUTF8(String url) {
        String result = url;
        try {
            result = URLEncoder.encode(url, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    /**
     * 随机获取指定范围的随机数
     *
     * @return
     */
    public static Integer getIntRandom(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * 指定方向的补足字段
     *
     * @param localStr  原字段
     * @param strLength 补足长度
     * @param addStr    补足内容
     * @param direction 方向：-1-左， 1-右
     * @return
     */
    public static String addStringToLength(String localStr, String addStr, int strLength, int direction) {
        int strLen = localStr.length();
        if (strLen < strLength) {
            while (strLen < strLength) {
                StringBuffer sb = new StringBuffer();
                if (direction < 0) {
                    sb.append(addStr).append(localStr);
                } else {
                    sb.append(localStr).append(addStr);
                }
                localStr = sb.toString();
                strLen = localStr.length();
            }
        }
        return localStr;
    }

    public static boolean isNull(String str) {
        boolean isNull = false;
        if (str == null || "".equals(str))
            isNull = true;
        return isNull;
    }

    public static String getDepositPeriod(String num, String yom) {
        String str = "0";
        if (!StringUtils.isNull(yom)) {
            if ("Y".equals(yom)) {
                str = 12 * Integer.parseInt(num) + "";
            } else if ("M".equals(yom)) {
                str = num;
            }
        }
        return str;
    }

    public static String getDepositPeriod(String yom) {
        String str = "0";

        if (!StringUtils.isNull(yom)) {
            if (yom.endsWith("Y")) {
                String num = yom.replace("Y", "");
                str = 12 * Integer.parseInt(num) + "";
            } else if (yom.endsWith("M")) {
                String num = yom.replace("M", "");
                str = num;
            }
        }
        return str;
    }

    public static void main(String[] args) {
        System.out.println(StringUtils.getDepositPeriod("5Y"));
        System.out.println(StringUtils.getDepositPeriod("5", "Y"));
        System.out.println(StringUtils.getDepositPeriod("6", "M"));
    }
}
