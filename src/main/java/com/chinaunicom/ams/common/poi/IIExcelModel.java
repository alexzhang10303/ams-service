package com.chinaunicom.ams.common.poi;

import cn.afterturn.easypoi.handler.inter.IExcelDataModel;
import cn.afterturn.easypoi.handler.inter.IExcelModel;
import com.chinaunicom.ams.common.page.PageModel;

/**
 * @author Caozhitong
 * @description: 自定义IExcelModel
 * @date: 2020-11-15 13:47
 * @copyright: 2021, All Rights Reserved.
 */
public class IIExcelModel extends PageModel implements IExcelModel, IExcelDataModel {

    private String errorMsg;
    private Integer rowNum;

    @Override
    public Integer getRowNum() {
        return this.rowNum;
    }

    @Override
    public void setRowNum(Integer rowNum) {
        this.rowNum = rowNum;
    }

    @Override
    public String getErrorMsg() {
        return errorMsg;
    }

    @Override
    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

}
