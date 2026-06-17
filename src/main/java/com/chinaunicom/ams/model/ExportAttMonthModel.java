package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class ExportAttMonthModel implements Serializable {
    @Excel(name = "工号",width = 15,orderNum = "0")
    private String hrNo;

    @Excel(name = "姓名", width = 15,orderNum = "1")
    private String userName;

    @Excel(name = "所属单位", width = 15,orderNum = "2")
    private String groupName;

    @Excel(name = "考勤班次", width = 15,orderNum = "3")
    private Long attendanceCount;

    @Excel(name = "出勤数", width = 15,orderNum = "4")
    private Long onDutyCount;

    @Excel(name = "缺勤数", width = 15,orderNum = "5")
    private Long offDutyCount;

    @Excel(name = "应到工时", width = 15,orderNum = "6")
    private BigDecimal hours;

    @Excel(name = "实到工时", width = 15,orderNum = "7")
    private BigDecimal realHours;
}
