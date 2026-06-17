package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class ExportStationModel implements Serializable {

    @Excel(name = "工号", width = 15,orderNum = "0")
    private String hrNo;

    @Excel(name = "人员", width = 15,orderNum = "1")
    private String userName;

    @Excel(name = "日期", width = 15,orderNum = "2")
    private String teamDate;

    @Excel(name = "大队", width = 15,orderNum = "3")
    private String groupName;

    @Excel(name = "驻点单位",width = 15,orderNum = "4")
    private String customerName;

    @Excel(name = "岗位", width = 15,orderNum = "5")
    private String stationName;

    @Excel(name = "班次", width = 15,orderNum = "6")
    private String teamName;

    @Excel(name = "时间", width = 15,orderNum = "7")
    private String teamNameStr;

    @Excel(name = "上岗时间", width = 15,orderNum = "8")
    private String onDutyTime;

    @Excel(name = "离岗时间", width = 15,orderNum = "9")
    private String offDutyTime;

    @Excel(name = "状态", width = 15,orderNum = "10")
    private String status;

    @Excel(name = "工时", width = 15,orderNum = "11")
    private BigDecimal hours;

    @Excel(name = "班次类型", width = 15,orderNum = "12")
    private String type;
}
