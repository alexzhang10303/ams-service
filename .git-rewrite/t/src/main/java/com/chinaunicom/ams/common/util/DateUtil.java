package com.chinaunicom.ams.common.util;

import com.chinaunicom.ams.common.constant.DatetimePattern;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 日期工具类
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-05 下午 4:09
 * @version: 1.0.0
 */
public class DateUtil {
    /**
     * date2比date1多的天数
     *
     * @param date1
     * @param
     * @return
     */
    public static int differentDays(String date1) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(simpleDateFormat.parse(date1));
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(new Date());
        int day1 = cal1.get(Calendar.DAY_OF_YEAR);
        int day2 = cal2.get(Calendar.DAY_OF_YEAR);

        int year1 = cal1.get(Calendar.YEAR);
        int year2 = cal2.get(Calendar.YEAR);
        //同一年
        if (year1 != year2) {
            int timeDistance = 0;
            for (int i = year1; i < year2; i++) {
                //闰年
                if (i % 4 == 0 && i % 100 != 0 || i % 400 == 0) {
                    timeDistance += 366;
                } else {
                    //不是闰年
                    timeDistance += 365;
                }
            }

            return timeDistance + (day2 - day1);
        } else {
            //不同年
            return day2 - day1;
        }
    }

    /**
     * 根据格式获取当期日期字符串
     *
     * @param datetimePattern
     * @return
     */
    public static String getCurrentDateTime(DatetimePattern datetimePattern) {
        return DateTimeFormatter.ofPattern(datetimePattern.pattern()).format(LocalDateTime.now());
    }

    /**
     * 格式化字符串日期为其他格式
     *
     * @param srcDateString
     * @param srcPattern
     * @param descPattern
     * @return
     */
    public static String formatDateString(String srcDateString, DatetimePattern srcPattern, DatetimePattern descPattern) {
        LocalDateTime localDateTime = formatStringToLocalDateTime(srcDateString, srcPattern);
        return formatDateTimeToString(descPattern, localDateTime);
    }

    /**
     * LocalDateTime 转日期字符串
     *
     * @param datetimePattern
     * @param dateTime
     * @return
     */
    public static String formatDateTimeToString(DatetimePattern datetimePattern, LocalDateTime dateTime) {
        return DateTimeFormatter.ofPattern(datetimePattern.pattern()).format(dateTime);
    }

    /**
     * LocalDate转日期字符串
     *
     * @param datetimePattern
     * @param date
     * @return
     */
    public static String formatDateToString(DatetimePattern datetimePattern, LocalDate date) {
        return DateTimeFormatter.ofPattern(datetimePattern.pattern()).format(date);
    }

    /**
     * 字符串日期转为LocalDateTime
     *
     * @param dateTime
     * @param datetimePattern
     * @return
     */
    public static LocalDateTime formatStringToLocalDateTime(String dateTime, DatetimePattern datetimePattern) {
        return LocalDateTime.parse(dateTime, DateTimeFormatter.ofPattern(datetimePattern.pattern()));
    }

    /**
     * 字符串日期转为LocalDate
     *
     * @param date
     * @param datetimePattern
     * @return
     */
    public static LocalDate formatStringToLocalDate(String date, DatetimePattern datetimePattern) {
        return LocalDate.parse(date, DateTimeFormatter.ofPattern(datetimePattern.pattern()));
    }

    /**
     * 字符串日期转为LocalDate
     *
     * @param date
     * @return
     */
    public static LocalDate formatDateToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * 字符串日期转为 LocalDateTime
     *
     * @param date
     * @return
     */
    public static LocalDateTime formatDateToLocalDateTime(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * Date日期转为 LocalDateTime字符串
     *
     * @param date
     * @return
     */
    public static String formatDateToLocalDateTimeString(Date date, DatetimePattern datetimePattern) {
        return formatDateTimeToString(datetimePattern, formatDateToLocalDateTime(date));
    }

    /**
     * 获取当前时间
     *
     * @return yyyy-MM-dd HH:mm:ss
     */
    public static String getNowTimeStr() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return simpleDateFormat.format(Calendar.getInstance().getTime());
    }

    /**
     * 获取前一天日期
     */
    public static String getLastDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, -1);
        return simpleDateFormat.format(calendar.getTime());
    }

    /**
     * 获取当前日期
     */
    public static String getNowDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        return simpleDateFormat.format(new Date());
    }

    /**
     * 将毫秒数转换为日时分秒，
     *
     * @param milliseconds
     * @return
     */
    public static String millisecondsToDHmsS(Long milliseconds) {
        Integer ss = 1000;
        Integer mi = ss * 60;
        Integer hh = mi * 60;
        Integer dd = hh * 24;

        Long day = milliseconds / dd;
        Long hour = (milliseconds - day * dd) / hh;
        Long minute = (milliseconds - day * dd - hour * hh) / mi;
        Long second = (milliseconds - day * dd - hour * hh - minute * mi) / ss;
        Long milliSecond = milliseconds - day * dd - hour * hh - minute * mi - second * ss;

        StringBuffer sb = new StringBuffer();
        if (day > 0) {
            sb.append(day + "天");
        }
        sb.append(hour).append(":").append(minute).append(":").append(second).append(":").append(milliSecond);
        return sb.toString();
    }

    /**
     * 获取日期范围内的每一天
     *
     * @param beginTime
     * @param endTime
     * @return
     */
    public static List<String> findDaysStr(String beginTime, String endTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dBegin = null;
        Date dEnd = null;
        List<String> daysStrList = new ArrayList<String>();
        try {
            dBegin = sdf.parse(beginTime);
            dEnd = sdf.parse(endTime);

            daysStrList.add(sdf.format(dBegin));
            Calendar calBegin = Calendar.getInstance();
            calBegin.setTime(dBegin);
            Calendar calEnd = Calendar.getInstance();
            calEnd.setTime(dEnd);
            while (dEnd.after(calBegin.getTime())) {
                calBegin.add(Calendar.DAY_OF_MONTH, 1);
                String dayStr = sdf.format(calBegin.getTime());
                daysStrList.add(dayStr);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return daysStrList;
    }


    public static LocalDateTime strToLdt(String str) {
        LocalDate localDate = LocalDate.parse(str, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        ZoneId zoneId = ZoneId.systemDefault();
        ZonedDateTime zdt = localDate.atStartOfDay(zoneId);
        Date date = Date.from(zdt.toInstant());
        Instant istant = date.toInstant();
        LocalDateTime localDateTime = istant.atZone(zoneId).toLocalDateTime();
        return localDateTime;
    }

    public static void main(String[] args) throws Exception {
        LocalDate localDate = LocalDate.parse("2013-09-09", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        ZoneId zoneId = ZoneId.systemDefault();
        ZonedDateTime zdt = localDate.atStartOfDay(zoneId);
        Date date = Date.from(zdt.toInstant());
        System.out.println(date);
        Instant istant = date.toInstant();
        LocalDateTime localDateTime = istant.atZone(zoneId).toLocalDateTime();
        System.out.println(localDateTime);
    }
}
