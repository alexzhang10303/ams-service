package com.chinaunicom.ams.model;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.AttendanceRecordInfo;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class UserAttendanceModel {
    private List<AttendanceRecordInfo> teamDateList;
    private IPageInfo<AttendanceRecordModel> userAttendanceList;
}
