package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.annotation.Base64ByteData;
import com.chinaunicom.ams.common.page.PageDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AttendanceRecordInfoDto extends PageDto {
    @ApiModelProperty(value = " 排班ID列表 类型List")
    private List<Long> confirmIdList;

    @ApiModelProperty(value = " 排班人员ID列表 类型List")
    private List<Long> userIdList;

    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 用户ID 类型Long")
    private Long userId;

    @ApiModelProperty(value = " 所属班组ID 类型Long")
    private Long teamId;

    @ApiModelProperty(value = " 排班日期 类型LocalDateTime")
    private LocalDate teamDate;

    @ApiModelProperty(value = " 工时 类型Long")
    private String hours;

    @ApiModelProperty(value = " 上班时间 类型LocalDateTime")
    private LocalDateTime onDutyTime;

    @ApiModelProperty(value = " 上班打卡状态：1-已打卡，2-未打卡，3-迟到 类型Long")
    private Long onDutyStatus;

    @ApiModelProperty(value = " 上班打卡经度 类型BigDecimal")
    private BigDecimal onDutyLongitude;

    @ApiModelProperty(value = " 上班打卡纬度 类型BigDecimal")
    private BigDecimal onDutyLatitude;

    @ApiModelProperty(value = " 下班时间 类型LocalDateTime")
    private LocalDateTime offDutyTime;

    @ApiModelProperty(value = " 下班打卡状态：1-已打卡，2-未打卡，3-早退 类型Long")
    private Long offDutyStatus;

    @ApiModelProperty(value = " 下班打卡经度 类型BigDecimal")
    private BigDecimal offDutyLongitude;

    @ApiModelProperty(value = " 下班打卡纬度 类型BigDecimal")
    private BigDecimal offDutyLatitude;

    @ApiModelProperty(value = " 考勤状态：1-正常，2-异常，3-请假 类型Long")
    private Long status;

    @ApiModelProperty(value = " 排班类型：1-正常，2-加班，3-调班 类型Long")
    private Long recordType;

    @ApiModelProperty(value = " 排班确认状态：1-未下发，2-已下发，3-已确认 类型Long")
    private Long teamConfirmStatus;

    @ApiModelProperty(value = " 考勤确认状态：1-未下发，2-已下发，3-已确认 类型Long")
    private Long attendanceConfirmStatus;

    @ApiModelProperty(value = " 班组id 类型List")
    private List<Long> shiftList;

    @ApiModelProperty(value = " 考勤id 类型List")
    private List<Long> attendanceList;

    @ApiModelProperty(value = " 开始时间 类型String")
    private String startDate;

    @ApiModelProperty(value = " 结束时间 类型String")
    private String endDate;

    @ApiModelProperty(value = " 排班确认批次号 类型String")
    private String shiftBatchNo;

    @ApiModelProperty(value = " 考勤确认批次号 类型String")
    private String attendanceBatchNo;

    @ApiModelProperty(value = " 替换人员id 类型Long")
    private Long replaceUserId;

    @ApiModelProperty(value = " 照片image 类型String, BASE64，不需要包括base64头信息")
    @Base64ByteData(base64Valid = true, message = "文件字节码信息错误, 请确定是否为BASE64加密!")
    @Base64ByteData(base64Valid = false, dataLenValid = true,
            message = "文件字节码大小超过限制!", limitSize = 9L)
    private String image;

    @ApiModelProperty(value = " 驻点id 类型Long")
    private Long customerId;

    @ApiModelProperty(value = " 岗位id 类型Long")
    private Long stationId;

    @ApiModelProperty(value = " 所属组织id 类型Long")
    private Long groupId;

    @ApiModelProperty(value = " 排班日期 类型String")
    private String teamDateStr;

    @ApiModelProperty(value = " 有效打卡半径 类型Long")
    private Long currentRadius;

    @ApiModelProperty(value = " 是否全部确认排班 类型Long")
    private Long isAllSelected;

    @ApiModelProperty(value = " 当前打卡排班Id 类型Long")
    private Long shiftInfoId;

    @ApiModelProperty(value = " 用户姓名 类型String")
    private String userName;

    @ApiModelProperty(value = " 当前打卡排班Id 类型Long")
    private Long attendanceId;

    @ApiModelProperty(value = " 导入人姓名 类型String")
    private String importName;

    @ApiModelProperty(value = " 导入开始时间 类型String")
    private String importStartDate;

    @ApiModelProperty(value = " 导入结束时间 类型String")
    private String importEndDate;


}
