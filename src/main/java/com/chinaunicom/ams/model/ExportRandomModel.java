package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ExportRandomModel implements Serializable {
    @Excel(name = "所属组织",width = 15,orderNum = "0")
    private String groupName;

    @Excel(name = "员工号", width = 15,orderNum = "1")
    private String hrNo;

    @Excel(name = "姓名", width = 15,orderNum = "2")
    private String userName;

    @Excel(name = "抽查时间", width = 15,orderNum = "3")
    private String checkTime;

    @Excel(name = "打卡时间", width = 15,orderNum = "4")
    private String recordTime;

    @Excel(name = "当前岗位", width = 15,orderNum = "5")
    private String stationName;

    @Excel(name = "状态", width = 15,orderNum = "6")
    private String status;
}
