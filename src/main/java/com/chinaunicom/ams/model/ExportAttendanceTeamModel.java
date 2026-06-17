package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author: Alexzhang
 * @sice: Created by  2021/11/22 16:24
 * @version: 1.0.0
 */
@Data
public class ExportAttendanceTeamModel  implements Serializable {
    @Excel(name = "工号",width = 15,orderNum = "0")
    private String hrNo;

    @Excel(name = "姓名", width = 15,orderNum = "1")
    private String userName;

    @Excel(name = "月份", width = 15,orderNum = "2")
    private String month;

    @Excel(name = "大队", width = 15,orderNum = "3")
    private String upperGroupName;

    @Excel(name = "小队", width = 15,orderNum = "4")
    private String groupName;

    @Excel(name = "驻点", width = 15,orderNum = "5")
    private String customerName;

    @Excel(name = "岗位", width = 15,orderNum = "6")
    private String stationName;

    @Excel(name = "班次", width = 15,orderNum = "7")
    private String teamName;

    @Excel(name = "1号", orderNum = "8", width = 15)
    private String check1;

    @Excel(name = "2号", orderNum = "9", width = 15)
    private String check2;

    @Excel(name = "3号", orderNum = "10", width = 15)
    private String check3;

    @Excel(name = "4号", orderNum = "11", width = 15)
    private String check4;

    @Excel(name = "5号", orderNum = "12", width = 15)
    private String check5;

    @Excel(name = "6号", orderNum = "13", width = 15)
    private String check6;

    @Excel(name = "7号", orderNum = "14", width = 15)
    private String check7;

    @Excel(name = "8号", orderNum = "15", width = 15)
    private String check8;

    @Excel(name = "9号", orderNum = "16", width = 15)
    private String check9;

    @Excel(name = "10号", orderNum = "17", width = 15)
    private String check10;

    @Excel(name = "11号", orderNum = "18", width = 15)
    private String check11;

    @Excel(name = "12号", orderNum = "19", width = 15)
    private String check12;

    @Excel(name = "13号", orderNum = "20", width = 15)
    private String check13;

    @Excel(name = "14号", orderNum = "21", width = 15)
    private String check14;

    @Excel(name = "15号", orderNum = "22", width = 15)
    private String check15;

    @Excel(name = "16号", orderNum = "23", width = 15)
    private String check16;

    @Excel(name = "17号", orderNum = "24", width = 15)
    private String check17;

    @Excel(name = "18号", orderNum = "25", width = 15)
    private String check18;

    @Excel(name = "19号", orderNum = "26", width = 15)
    private String check19;

    @Excel(name = "20号", orderNum = "27", width = 15)
    private String check20;

    @Excel(name = "21号", orderNum = "28", width = 15)
    private String check21;

    @Excel(name = "22号", orderNum = "29", width = 15)
    private String check22;

    @Excel(name = "23号", orderNum = "30", width = 15)
    private String check23;

    @Excel(name = "24号", orderNum = "31", width = 15)
    private String check24;

    @Excel(name = "25号", orderNum = "32", width = 15)
    private String check25;

    @Excel(name = "26号", orderNum = "33", width = 15)
    private String check26;

    @Excel(name = "27号", orderNum = "34", width = 15)
    private String check27;

    @Excel(name = "28号", orderNum = "35", width = 15)
    private String check28;

    @Excel(name = "29号", orderNum = "36", width = 15)
    private String check29;

    @Excel(name = "30号", orderNum = "37", width = 15)
    private String check30;

    @Excel(name = "31号", orderNum = "38", width = 15)
    private String check31;
}
