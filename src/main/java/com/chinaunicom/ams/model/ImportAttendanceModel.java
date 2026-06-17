package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.chinaunicom.ams.common.poi.IIExcelModel;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
@Data
public class ImportAttendanceModel extends IIExcelModel {
    @Excel(name = "所属驻点", orderNum = "0", width = 15)
    @NotBlank(message = "所属驻点不能为空！", groups = {ValidGroup.ImportAttendance.class})
    @Length(min = 0, max = 50, message = "所属驻点最长50位", groups = {ValidGroup.ImportAttendance.class})
    private String customerName;

    @Excel(name = "所属岗位", orderNum = "1", width = 15)
    @NotBlank(message = "所属岗位不能为空！", groups = {ValidGroup.ImportAttendance.class})
    @Length(min = 0, max = 50, message = "所属岗位最长50位", groups = {ValidGroup.ImportAttendance.class})
    private String stationName;

    @Excel(name = "所属班组", orderNum = "2", width = 15)
    @NotBlank(message = "所属班组不能为空！", groups = {ValidGroup.ImportAttendance.class})
    @Length(min = 0, max = 50, message = "所属班组最长50位", groups = {ValidGroup.ImportAttendance.class})
    private String teamName;

    @Excel(name = "员工号", orderNum = "3", width = 15)
    @NotBlank(message = "员工编号不能为空！", groups = {ValidGroup.ImportAttendance.class})
    @Length(min = 0, max = 20, message = "员工编号最长20位", groups = {ValidGroup.ImportAttendance.class})
    private String hrNo;

    @Excel(name = "员工姓名", orderNum = "4", width = 15)
    @NotBlank(message = "员工姓名不能为空！", groups = {ValidGroup.ImportAttendance.class})
    @Length(min = 0, max = 20, message = "员工姓名最长20位", groups = {ValidGroup.ImportAttendance.class})
    private String userName;

    @Excel(name = "1号", orderNum = "5", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check1;

    @Excel(name = "2号", orderNum = "6", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check2;

    @Excel(name = "3号", orderNum = "7", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check3;

    @Excel(name = "4号", orderNum = "8", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check4;

    @Excel(name = "5号", orderNum = "9", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check5;

    @Excel(name = "6号", orderNum = "10", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check6;

    @Excel(name = "7号", orderNum = "11", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check7;

    @Excel(name = "8号", orderNum = "12", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check8;

    @Excel(name = "9号", orderNum = "13", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check9;

    @Excel(name = "10号", orderNum = "14", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check10;

    @Excel(name = "11号", orderNum = "15", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check11;

    @Excel(name = "12号", orderNum = "16", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check12;

    @Excel(name = "13号", orderNum = "17", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check13;

    @Excel(name = "14号", orderNum = "18", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check14;

    @Excel(name = "15号", orderNum = "19", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check15;

    @Excel(name = "16号", orderNum = "20", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check16;

    @Excel(name = "17号", orderNum = "21", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check17;

    @Excel(name = "18号", orderNum = "22", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check18;

    @Excel(name = "19号", orderNum = "23", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check19;

    @Excel(name = "20号", orderNum = "24", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check20;

    @Excel(name = "21号", orderNum = "25", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check21;

    @Excel(name = "22号", orderNum = "26", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check22;

    @Excel(name = "23号", orderNum = "27", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check23;

    @Excel(name = "24号", orderNum = "28", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check24;

    @Excel(name = "25号", orderNum = "29", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check25;

    @Excel(name = "26号", orderNum = "30", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check26;

    @Excel(name = "27号", orderNum = "31", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check27;

    @Excel(name = "28号", orderNum = "32", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check28;

    @Excel(name = "29号", orderNum = "33", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check29;

    @Excel(name = "30号", orderNum = "34", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check30;

    @Excel(name = "31号", orderNum = "35", width = 15)
    @Length(min = 0, max = 2, message = "是否排班最长1位", groups = {ValidGroup.ImportAttendance.class})
    private String check31;
}
