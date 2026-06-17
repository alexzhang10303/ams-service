package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.AttendanceRecordInfo;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class AppAttendanceModel extends AttendanceRecordInfo {

    private BigDecimal totalHours;
    private BigDecimal totalDays;
    private BigDecimal totalError;

    private List<AppShiftModel> attendanceList;
}
