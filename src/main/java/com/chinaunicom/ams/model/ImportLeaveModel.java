package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.chinaunicom.ams.common.poi.IIExcelModel;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Data
public class ImportLeaveModel extends IIExcelModel {
    @Excel(name = "员工号", orderNum = "0", width = 15)
    @NotBlank(message = "员工编号不能为空！", groups = {ValidGroup.ImportAnnalLeave.class})
    @Length(min = 0, max = 20, message = "员工编号最长20位", groups = {ValidGroup.ImportAnnalLeave.class})
    private String hrNo;

    @Excel(name = "年份", orderNum = "1", width = 15)
    @NotBlank(message = "年份不能为空！", groups = {ValidGroup.ImportAnnalLeave.class})
    @Length(min = 0, max = 20, message = "年份最长20位", groups = {ValidGroup.ImportAnnalLeave.class})
    private String year;

    @Excel(name = "年假数", orderNum = "2", width = 15)
    @NotBlank(message = "年假数不能为空！", groups = {ValidGroup.ImportAnnalLeave.class})
    @Length(min = 0, max = 20, message = "年假数最长20位", groups = {ValidGroup.ImportAnnalLeave.class})
    private String annualLeave;

    @Excel(name = "截止日期", orderNum = "3", width = 15)
    @NotBlank(message = "截止日期不能为空！", groups = {ValidGroup.ImportAnnalLeave.class})
    @Length(min = 0, max = 20, message = "截止日期最长20位", groups = {ValidGroup.ImportAnnalLeave.class})
    private String expiringDate;
}
