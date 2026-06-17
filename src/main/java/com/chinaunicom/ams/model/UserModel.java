package com.chinaunicom.ams.model;


import com.chinaunicom.ams.entity.Role;
import com.chinaunicom.ams.entity.UserInfo;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户Model
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-12 下午 2:50
 * @version: 1.0.0
 */
@Data
public class UserModel extends UserInfo {

    private Long rowNum;
    private String createdName;
    private String groupName;
    private String statusDesc;
    private Long userId;
    private Long userCount;

    private String reportDate;
    private String createDateStr;

    private Long groupId;
    private Long userGroupId;
    private Long customerId;
    private Long stationId;
    private String customerName;
    private String stationName;
    private Long teamId;
    private String teamName;
    private Long teamConfirmStatus;//排班确认状态

    private Long isEmpty;//0-空闲 1-有班次
    private String randomStatus;
    private String teamDateStr;
    private String teamTimeStr;
    private String randomCondition;

    private Long attendanceCount;//考勤班次
    private Long onDutyCount;//出勤数
    private Long offDutyCount;//缺勤数
    private BigDecimal hours;//应到工时
    private BigDecimal realHours;//实到工时
    private BigDecimal overTimeHours;//加班工时
    private BigDecimal sickLeaveHours;//病假
    private BigDecimal casualLeaveHours;//事假
    private BigDecimal leaveHoursTotal;//总请假数
    private BigDecimal leaveHours;//个人请假时长
    private String startDate;
    private String endDate;
    private String queryDate;
    private Long attendanceRecordId;

    private Long departJobRange;//离岗距离

    private List<String> attendanceDateList;//有考勤记录的日期list
    private List<String> errorDateList;//有异常的考勤记录的日期list
    private List<String> leaveDateList;//有请假的考勤记录的日期list


    //待确认排班信息
    private List<AppShiftModel> unConfirmTeamList;

    //待确认考勤信息
    private BigDecimal totalHours;
    private BigDecimal totalDays;
    private BigDecimal totalError;
    private List<AppShiftModel> unConfirmAttendanceList;

    private List<Role> roles;

    private LocalDateTime onDutyTime;//上班打卡时间
    private LocalDateTime offDutyTime;//上班打卡时间
}
