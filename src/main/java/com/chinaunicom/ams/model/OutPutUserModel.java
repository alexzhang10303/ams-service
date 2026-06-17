package com.chinaunicom.ams.model;

import cn.afterturn.easypoi.excel.annotation.Excel;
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
public class OutPutUserModel implements Serializable {
    @Excel(name = "员工号", width = 15,isImportField = "true_st")
    private String hrNo;

    @Excel(name = "姓名", width = 15,isImportField = "true_st")
    private String userName;

    @Excel(name = "身份证", width = 15,isImportField = "true_st")
    private String idCard;

    @Excel(name = "手机号", width = 15,isImportField = "true_st")
    private String phone;

    @Excel(name = "所属组织",width = 15,isImportField = "true_st")
    private String groupId;

    @Excel(name = "职级", width = 15,isImportField = "true_st")
    private String hrLevel;
}
