package com.chinaunicom.ams.controller;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.chinaunicom.ams.common.annotation.JwtIgnore;
import com.chinaunicom.ams.common.constant.Constants;

import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.model.OutPutUserModel;
import com.chinaunicom.ams.model.OutputAttendanceModel;
import com.chinaunicom.ams.model.OutputTeamSelectionModel;
import com.chinaunicom.ams.service.TeamService;
import com.chinaunicom.ams.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.apache.catalina.User;
import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.DVConstraint;
import org.apache.poi.hssf.usermodel.HSSFDataValidation;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFDataValidation;
import org.apache.poi.xssf.usermodel.XSSFDataValidationConstraint;
import org.apache.poi.xssf.usermodel.XSSFDataValidationHelper;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.*;

/**
 * 首页管理Controller
 *
 * @author: alexzhang
 * @sice: Created by 2020-11-06 上午 08:36
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Index")
@Api(value = "IndexPageController", tags = "首页Controller")
public class IndexPageController {

    @Autowired
    private TeamService teamService;
    @Autowired
    private UserService userService;


    @JwtIgnore
    @ApiOperation(value = "下载模板", notes = "请求参数: templateName（必填，模板名称：user，annual）")
    @ApiImplicitParam(name = "templateName", value = "模板名称", required = true, paramType = "path")
    @PostMapping("/downloadTemplate/{templateName}")
    public void downloadTemplate(@PathVariable("templateName") String templateName, HttpServletResponse response) throws Exception {
        String templateFileName = Constants.TemplateEnum.convertTemplateNameToFile(templateName);
        ClassPathResource classPathResource = new ClassPathResource("templates/" + templateFileName);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/octet-stream; charset=UTF-8");
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(templateFileName, "UTF-8"));
        try (InputStream inputStream = classPathResource.getInputStream();
             ServletOutputStream outputStream = response.getOutputStream()) {
            IOUtils.copy(inputStream, outputStream);
            response.flushBuffer();
        } catch (Exception e) {
            throw new IllegalArgumentException("下载失败！");
        }
    }

    @JwtIgnore
    @ApiOperation(value = "下载排班模板", notes = "请求参数: templateName（必填，模板名称：schedule）")
    @ApiImplicitParam(name = "templateName", value = "模板名称", required = true, paramType = "path")
    @PostMapping("/downloadScheduleTemplate/{templateName}")
    public void downloadScheduleTemplate(@PathVariable("templateName") String templateName, HttpServletResponse response) throws Exception {
        //Map<String, List<String>> dropListMapping = teamService.getTeamSheetTemp();
        //OutputTeamSelectionModel model = teamService.teamSheet();


        EasyPoiUtils.exportExcelTemplate(OutputAttendanceModel.class, null, "排班导入模板", "排班信息",response);
    }

    @JwtIgnore
    @ApiOperation(value = "下载人事模板", notes = "请求参数: templateName（必填，模板名称：user）")
    @ApiImplicitParam(name = "templateName", value = "模板名称", required = true, paramType = "path")
    @PostMapping("/downloadUserTemplate/{templateName}")
    public void downloadUserTemplate(@PathVariable("templateName") String templateName, HttpServletResponse response) throws Exception {
        Map<Integer, String[]> dropListMapping = userService.getUserBatchTemp();
        EasyPoiUtils.exportExcelTemplateAction(OutPutUserModel.class, null, "人事导入模板", "人事信息",response, dropListMapping);
    }
}
