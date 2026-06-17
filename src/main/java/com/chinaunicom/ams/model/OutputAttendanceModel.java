package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.chinaunicom.ams.common.poi.IIExcelModel;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class OutputAttendanceModel implements Serializable {

    private static final long serialVersionUID=1L;

    @Excel(name = "所属驻点", width = 15,isImportField = "true_st")
    private String customer;

    @Excel(name = "所属岗位", width = 15,isImportField = "true_st")
    private String station;

    @Excel(name = "所属班组", width = 15,isImportField = "true_st")
    private String team;

    @Excel(name = "员工号", width = 15,isImportField = "true_st")
    private String hrNo;

    @Excel(name = "员工姓名", width = 15,isImportField = "true_st")
    private String userName;

    @Excel(name = "1号", width = 5,isImportField = "true_st")
    private String check1;

    @Excel(name = "2号", width = 5,isImportField = "true_st")
    private String check2;

    @Excel(name = "3号", width = 5,isImportField = "true_st")
    private String check3;

    @Excel(name = "4号", width = 5,isImportField = "true_st")
    private String check4;

    @Excel(name = "5号", width = 5,isImportField = "true_st")
    private String check5;

    @Excel(name = "6号", width = 5,isImportField = "true_st")
    private String check6;

    @Excel(name = "7号", width = 5,isImportField = "true_st")
    private String check7;

    @Excel(name = "8号", width = 5,isImportField = "true_st")
    private String check8;

    @Excel(name = "9号", width = 5,isImportField = "true_st")
    private String check9;

    @Excel(name = "10号", width = 5,isImportField = "true_st")
    private String check10;

    @Excel(name = "11号", width = 5,isImportField = "true_st")
    private String check11;

    @Excel(name = "12号", width = 5,isImportField = "true_st")
    private String check12;

    @Excel(name = "13号", width = 5,isImportField = "true_st")
    private String check13;

    @Excel(name = "14号", width = 5,isImportField = "true_st")
    private String check14;

    @Excel(name = "15号", width = 5,isImportField = "true_st")
    private String check15;

    @Excel(name = "16号", width = 5,isImportField = "true_st")
    private String check16;

    @Excel(name = "17号", width = 5,isImportField = "true_st")
    private String check17;

    @Excel(name = "18号", width = 5,isImportField = "true_st")
    private String check18;

    @Excel(name = "19号", width = 5,isImportField = "true_st")
    private String check19;

    @Excel(name = "20号", width = 5,isImportField = "true_st")
    private String check20;

    @Excel(name = "21号", width = 5,isImportField = "true_st")
    private String check21;

    @Excel(name = "22号", width = 5,isImportField = "true_st")
    private String check22;

    @Excel(name = "23号", width = 5,isImportField = "true_st")
    private String check23;

    @Excel(name = "24号", width = 5,isImportField = "true_st")
    private String check24;

    @Excel(name = "25号", width = 5,isImportField = "true_st")
    private String check25;

    @Excel(name = "26号", width = 5,isImportField = "true_st")
    private String check26;

    @Excel(name = "27号", width = 5,isImportField = "true_st")
    private String check27;

    @Excel(name = "28号", width = 5,isImportField = "true_st")
    private String check28;

    @Excel(name = "29号", width = 5,isImportField = "true_st")
    private String check29;

    @Excel(name = "30号", width = 5,isImportField = "true_st")
    private String check30;

    @Excel(name = "31号", width = 5,isImportField = "true_st")
    private String check31;

}
