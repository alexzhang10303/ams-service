package com.chinaunicom.ams.common.util;

import java.security.MessageDigest;

public class EncodeUtil {

    /**
     * MD5_加密-32位小写
     *
     * @author: alexzhang
     * @sice: Created by 2020-10-14 下午 4:09
     * @version: 1.0.0
     */
    public static String MD5_encrypt32(String encryptStr) {
        MessageDigest md5;
        try {
            md5 = MessageDigest.getInstance("MD5");
            byte[] md5Bytes = md5.digest(encryptStr.getBytes());
            StringBuffer hexValue = new StringBuffer();
            for (int i = 0; i < md5Bytes.length; i++) {
                int val = ((int) md5Bytes[i]) & 0xff;
                if (val < 16)
                    hexValue.append("0");
                hexValue.append(Integer.toHexString(val));
            }
            encryptStr = hexValue.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return encryptStr;
    }

    /**
     * MD5_加密-16位小写
     *
     * @author: alexzhang
     * @sice: Created by 2020-10-14 下午 4:09
     * @version: 1.0.0
     */
    public static String MD5_encrypt16(String encryptStr) {
        return MD5_encrypt32(encryptStr).substring(8, 24);
    }

    public static void main(String[] args){
        System.out.println(MD5_encrypt16("admin"));
    }
}