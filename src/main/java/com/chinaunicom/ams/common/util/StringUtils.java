package com.chinaunicom.ams.common.util;

import com.chinaunicom.ams.model.StationInfoModel;
import com.chinaunicom.ams.model.StationUserModel;

import java.net.URLEncoder;
import java.sql.Array;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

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

    /**
     * 通过身份证号获取年龄
     *
     * @param idCard
     */
    public static int getAgeByIdCard(String idCard) {
        int iAge = 0;
        Calendar cal = Calendar.getInstance();
        String year = idCard.substring(6, 10);
        int iCurrYear = cal.get(Calendar.YEAR);
        iAge = iCurrYear - Integer.valueOf(year);
        return iAge;
    }


    /**
     * 通过身份证号获取性别
     *
     * @param idCard
     */
    public static String getGenderByIdCard(String idCard) {
        String sGender = "未知";

        String sCardNum = idCard.substring(16, 17);
        if (Integer.parseInt(sCardNum) % 2 != 0) {
            sGender = "男";
        } else {
            sGender = "女";
        }
        return sGender;
    }

    /**
     * 生成排班和考勤确认批次号 排班T+yyyyMMddHHmmss 考勤A+yyyyMMddHHmmss
     *
     * @param type
     */
    public static String getBatchNo(String type) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        String batch_no = type + dateFormat.format(new Date());
        return batch_no;
    }

    public static LocalDateTime parseStrToLocalDateTime(String dateStr, String dateFormatStr) {
        DateTimeFormatter df = DateTimeFormatter.ofPattern(dateFormatStr);
        return LocalDateTime.parse(dateStr, df);
    }

    public static String parseLocalDateTimeToStr(LocalDateTime dateTime) {
        if(dateTime == null)
            return "";
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return df.format(dateTime);
    }

    public static LocalTime parseStrToLocalTime(String dateStr) {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("HH:mm:ss");
        return LocalTime.parse(dateStr, df);
    }

    public static Time parseStrToTime(String dateStr) {
        SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
        java.util.Date d = null;
        try {
            d = format.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return (new Time(d.getTime())).valueOf(dateStr);
    }

    public static LocalDate parseStrToLocalDate(String dateStr, String dateFormatStr) {
        DateTimeFormatter df = DateTimeFormatter.ofPattern(dateFormatStr);
        return LocalDate.parse(dateStr, df);
    }

    public static List<StationInfoModel> packageList(List<StationInfoModel> stationList, List<StationUserModel> userList) {
        if (stationList.size() > 0) {
            for (StationInfoModel sModel : stationList) {
                List<StationUserModel> list = new ArrayList<StationUserModel>();
                if (userList.size() > 0) {
                    for (StationUserModel uModel : userList) {
                        if (uModel.getStationId().equals(sModel.getId())) {
                            list.add(uModel);
                        }
                    }
                }
                sModel.setUserList(list);
            }
        }
        return stationList;
    }

    public static Long getIdByString(String name){
        String[] ss = name.split("-");
        return Long.valueOf(ss[0]);
    }
    

    public static void main(String[] args) {


        int i = getAgeByIdCard("320520196903054419");
        System.out.println(i);
    }
}
