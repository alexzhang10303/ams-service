package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class ExportLeaveModel implements Serializable {

    @Excel(name = "所属单位", width = 15,orderNum = "0")
    private String groupName;

    @Excel(name = "在编人数", width = 15,orderNum = "1")
    private Long userCount;

    @Excel(name = "应出勤", width = 15,orderNum = "2")
    private BigDecimal hours;

    @Excel(name = "实际出勤", width = 15,orderNum = "3")
    private BigDecimal realHours;

    @Excel(name = "总计请假", width = 15,orderNum = "4")
    private BigDecimal leaveHoursTotal;

    @Excel(name = "员工号", width = 15,orderNum = "5")
    private String hrNo;

    @Excel(name = "姓名", width = 15,orderNum = "6")
    private String userName;

    @Excel(name = "总计请假", width = 15,orderNum = "7")
    private BigDecimal leaveHours;

}
