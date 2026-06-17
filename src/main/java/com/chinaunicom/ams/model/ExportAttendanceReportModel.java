package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author: Alexzhang
 * @sice: Created by  2021/11/22 15:48
 * @version: 1.0.0
 */
@Data
public class ExportAttendanceReportModel implements Serializable {
    @Excel(name = "工号",width = 15,orderNum = "0")
    private String hrNo;

    @Excel(name = "姓名", width = 15,orderNum = "1")
    private String userName;

    @Excel(name = "月份", width = 15,orderNum = "2")
    private String month;

    @Excel(name = "大队", width = 15,orderNum = "3")
    private String groupName;

    @Excel(name = "驻点", width = 15,orderNum = "4")
    private String customerName;

    @Excel(name = "岗位", width = 15,orderNum = "5")
    private String stationName;

    @Excel(name = "应到工时", width = 15,orderNum = "6")
    private BigDecimal teamHours;

    @Excel(name = "实到工时", width = 15,orderNum = "7")
    private BigDecimal realHours;

    @Excel(name = "加班工时", width = 15,orderNum = "8")
    private BigDecimal overHours;

}
