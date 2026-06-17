package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.AttendanceRecordInfo;
import lombok.Data;



import java.math.BigDecimal;
import java.time.LocalTime;

@Data
public class AppShiftModel extends AttendanceRecordInfo {

    private String startDate;
    private String endDate;

    private String customerName;
    private String stationName;
    private BigDecimal stationLongitude;
    private BigDecimal stationLatitude;
    private String shiftName;
    private LocalTime startTime;
    private LocalTime endTime;
    private String shiftTypeDesc;
    private String confirmStatusDesc;
    private String attendanceStatusDesc;
    private String attendanceConfirmStatusDesc;
    private Long replaceUserId;
    private String replaceUserName;
    private String userName;
    private String groupName;
    private String hrNo;
    private Long isCheck;

}
