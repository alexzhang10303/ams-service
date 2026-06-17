package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.chinaunicom.ams.common.poi.IIExcelModel;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

@Data
public class ImportUserModel extends IIExcelModel {
    @Excel(name = "员工号", orderNum = "0", width = 15)
    @NotBlank(message = "员工编号不能为空！", groups = {ValidGroup.ImportUser.class})
    @Length(min = 0, max = 20, message = "员工编号最长20位", groups = {ValidGroup.ImportUser.class})
    private String hrNo;

    @Excel(name = "姓名", orderNum = "1", width = 15)
    @NotBlank(message = "员工姓名不能为空！", groups = {ValidGroup.ImportUser.class})
    @Length(min = 0, max = 20, message = "员工姓名最长20位", groups = {ValidGroup.ImportUser.class})
    private String userName;

    @Excel(name = "身份证", orderNum = "2", width = 15)
    @NotBlank(message = "身份证不能为空！", groups = {ValidGroup.ImportUser.class})
    @Length(min = 0, max = 20, message = "身份证最长20位", groups = {ValidGroup.ImportUser.class})
    private String idCard;

    @Excel(name = "手机号", orderNum = "3", width = 15)
    @NotBlank(message = "联系电话不能为空！", groups = {ValidGroup.ImportUser.class})
    @Length(min = 0, max = 20, message = "联系电话最长20位", groups = {ValidGroup.ImportUser.class})
    private String phone;

    @Excel(name = "所属组织", orderNum = "4", width = 15)
    @NotBlank(message = "所属单位ID不能为空！", groups = {ValidGroup.ImportUser.class})
    private String groupName;

    @Excel(name = "职级", orderNum = "5", width = 15)
    @NotBlank(message = "职级不能为空！", groups = {ValidGroup.ImportUser.class})
    @Length(min = 0, max = 20, message = "职级最长20位", groups = {ValidGroup.ImportUser.class})
    private String hrLevel;
}
