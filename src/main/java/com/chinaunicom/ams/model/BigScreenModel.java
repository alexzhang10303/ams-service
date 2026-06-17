package com.chinaunicom.ams.model;

import lombok.Data;

import java.util.List;
@Data
public class BigScreenModel {
    private String dateStr;//当天日期

    private String timeStr;//当前时间

    private Long groupId;

    private Long teamCount;//今日总排班数

    private Long onDutyCount;//今日已打卡人数

    private Long disDutyCount;//今日未打卡人数

    private Long totalCount;//今日在岗人数

    private Long customerCount;//驻点数

    private Long stationCount;//岗位数

    private List<CustomerModel> customerStatList;//根据驻点统计数据

    private List<StationInfoModel> stationStatList;//根据岗位统计数据

    private List<UserModel> userDepartJobList;//离岗人员信息
}
