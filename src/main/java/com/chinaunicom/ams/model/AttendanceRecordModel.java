package com.chinaunicom.ams.model;

import com.chinaunicom.ams.common.page.PageModel;
import com.chinaunicom.ams.entity.AttendanceRecordInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class AttendanceRecordModel extends AttendanceRecordInfo {
    private Long rowNum;

    private String hrNo;

    private String recordTypeDesc;

    private String teamNameStr;

    private String attendanceStatus;

    private String userName;

    private Long customerCount;//驻点数

    private Long stationCount;//岗位数

    private Long teamCount;//班组数

    private Long userCount;//人员总数

    private Long groupId;

    private Long userGroupId;

    private Long customerId;

    private Long stationId;

    private String startDate;

    private String endDate;

    private String teamDateStr;

    private String customerName;

    private String groupName;

    private String stationName;

    private String teamName;

    private LocalTime startTime;

    private LocalTime endTime;

    private BigDecimal hours;//应到工时

    private BigDecimal realHours;//实到工时

    private String importName;

    private String importStartDate;

    private String importEndDate;

    private List<UserModel> userModelList;
}
