package com.chinaunicom.ams.common.poi;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.model.OutputAttendanceModel;
import com.chinaunicom.ams.model.OutputTeamSelectionModel;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.DVConstraint;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataValidation;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFDataValidation;
import org.apache.poi.xssf.usermodel.XSSFDataValidationConstraint;
import org.apache.poi.xssf.usermodel.XSSFDataValidationHelper;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author Caozhitong
 */
@Slf4j
public class EasyPoiUtils {

    /**
     * excel 导出
     *
     * @param list           数据
     * @param title          标题
     * @param sheetName      sheet名称
     * @param pojoClass      pojo类型
     * @param fileName       文件名称
     * @param isCreateHeader 是否创建表头
     * @param response
     */
    public static void exportExcel(List<?> list, String title, String sheetName, Class<?> pojoClass, String fileName,
                                   boolean isCreateHeader, HttpServletResponse response) throws IOException {
        ExportParams exportParams = new ExportParams(title, sheetName, ExcelType.XSSF);
        exportParams.setCreateHeadRows(isCreateHeader);
        defaultExport(list, pojoClass, fileName, response, exportParams);
    }

    /**
     * excel 导出
     *
     * @param list      数据
     * @param title     标题
     * @param sheetName sheet名称
     * @param pojoClass pojo类型
     * @param fileName  文件名称
     * @param response
     */
    public static void exportExcel(List<?> list, String title, String sheetName, Class<?> pojoClass,
                                   String fileName, HttpServletResponse response) throws IOException {
        if (org.springframework.util.StringUtils.isEmpty(title)) {
            defaultExport(list, pojoClass, fileName, response, new ExportParams(null, sheetName, ExcelType.XSSF));
        } else {
            defaultExport(list, pojoClass, fileName, response, new ExportParams(title, sheetName, ExcelType.XSSF));
        }
    }

    /**
     * excel 导出
     *
     * @param list         数据
     * @param pojoClass    pojo类型
     * @param fileName     文件名称
     * @param response
     * @param exportParams 导出参数
     */
    public static void exportExcel(List<?> list, Class<?> pojoClass, String fileName,
                                   ExportParams exportParams, HttpServletResponse response) throws IOException {
        defaultExport(list, pojoClass, fileName, response, exportParams);
    }

    /**
     * excel 导出
     *
     * @param list     数据
     * @param fileName 文件名称
     * @param response
     */
    public static void exportExcel(List<Map<String, Object>> list, String fileName,
                                   HttpServletResponse response) throws IOException {
        defaultExport(list, fileName, response);
    }

    /**
     * 导出模板
     *
     * @param pojoClass       类
     * @param titleName       标题名称，默认为空
     * @param sheetName       sheet名称，默认为空
     * @param response        响应流
     * @param dropListMapping 下拉列表
     * @throws IOException
     */
    public static void exportExcelTemplateAction(Class<?> pojoClass, String titleName, String fileName,String sheetName, HttpServletResponse response,
                                           Map<Integer, String[]> dropListMapping) throws IOException {
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(titleName, sheetName, ExcelType.XSSF), pojoClass, Lists.newArrayList());
        selectXSSFList(workbook, dropListMapping);
        downLoadExcel(fileName, response, workbook);
    }

    /**
     * 导出模板
     *
     * @param pojoClass       类
     * @param titleName       标题名称，默认为空
     * @param fileName        文件名称，不带扩展名
     * @param sheetName       sheet名称，默认为空
     * @param response        响应流
     * @param dropListMapping 下拉列表
     * @throws IOException
     */
    public static void exportExcelTemplate(Class<?> pojoClass, String titleName, String fileName, String sheetName,
                                           HttpServletResponse response, Map<String, List<String>> dropListMapping) throws IOException, InvalidFormatException {
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(titleName, sheetName, ExcelType.XSSF), pojoClass, Lists.newArrayList());
        cascade(workbook,dropListMapping,"source",0,3);
        downLoadExcel(fileName, response, workbook);
    }


    /**
     * 导出模板
     *
     * @param pojoClass       类
     * @param titleName       标题名称，默认为空
     * @param fileName        文件名称，不带扩展名
     * @param sheetName       sheet名称，默认为空
     * @param response        响应流
     * @param teamSelectionModel 下拉列表
     * @throws IOException
     */
    public static void exportExcelTemplate(Class<?> pojoClass, String titleName, String fileName, String sheetName,
                                           HttpServletResponse response, OutputTeamSelectionModel teamSelectionModel) throws IOException, InvalidFormatException {
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(titleName, sheetName, ExcelType.XSSF), pojoClass, Lists.newArrayList());
        formatMenu(workbook,teamSelectionModel,"source",0,3);
        downLoadExcel(fileName, response, workbook);
    }

    /**
     * 导出模板
     *
     * @param pojoClass       类
     * @param titleName       标题名称，默认为空
     * @param fileName        文件名称，不带扩展名
     * @param sheetName       sheet名称，默认为空
     * @param response        响应流
     * @throws IOException
     */
    public static void exportExcelTemplate(Class<?> pojoClass, String titleName, String fileName, String sheetName,
                                           HttpServletResponse response) throws IOException, InvalidFormatException {
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(titleName, sheetName, ExcelType.XSSF), pojoClass, Lists.newArrayList());
        downLoadExcel(fileName, response, workbook);
    }

    /**
     * 导出模板
     *
     * @param pojoClass       类
     * @param titleName       标题名称，默认为空
     * @param sheetName       sheet名称，默认为空
     * @param outputStream    响应流
     * @param dropListMapping 下拉列表
     * @throws IOException
     */
    public static void exportExcelTemplate(Class<?> pojoClass, String titleName, String sheetName, FileOutputStream outputStream,
                                           Map<String, List<String>> dropListMapping) throws IOException, InvalidFormatException {
        Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams(titleName, sheetName, ExcelType.XSSF), pojoClass, Lists.newArrayList());
        cascade(workbook,dropListMapping,"source",0,3);
        workbook.write(outputStream);
        outputStream.close();
    }


    public static void main(String[] args) throws IOException, InvalidFormatException {
//        List list = new ArrayList();
//        String file = "C:\\Users\\Alexzhang\\Desktop\\test.xlsx";
//        FileOutputStream stream = new FileOutputStream(file);
//        Map<String, List<String>> dorpListMapping = new HashMap<>();
//        dorpListMapping.put("驻点", new ArrayList<String>(Arrays.asList("一", "二", "三", "四", "五")));
//        dorpListMapping.put("岗位", new ArrayList<String>(Arrays.asList("一", "二", "三", "四", "五")));
//
//        exportExcelTemplate(OutputAttendanceModel.class, null, "", stream, dorpListMapping);

    }


    /**
     * firstRow 開始行號 根据此项目，默认为2(下标0开始)
     * dropListMapping 下拉内容
     */
    public static void selectXSSFList(Workbook workbook, Map<Integer, String[]> dropListMapping) {
        XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
        //  生成下拉列表
        XSSFDataValidationHelper dataValidationHelper = new XSSFDataValidationHelper(sheet);
        for (Integer column : dropListMapping.keySet()) {

            String[] explicitList = dropListMapping.get(column);

            if (column == 4)//组织架构
            {
                List<String> groupList = new ArrayList<String>(Arrays.asList(explicitList));

                //1.创建隐藏的sheet页。
                Sheet dataSourceSheet = workbook.createSheet("组织架构");
                workbook.setSheetHidden(workbook.getSheetIndex(dataSourceSheet), true);
                //2.循环赋值
                for (int i = 0, length = groupList.size(); i < length; i++) {
                    dataSourceSheet.createRow(i).createCell(0).setCellValue(groupList.get(i));
                }
                //3.设置隐藏
                workbook.setSheetHidden(1, true);
                //4.设置数据域
                String formula = "组织架构!$A$1:$A$" + (groupList.size() + 1) ;

                //  只对(x，x)单元格有效
                CellRangeAddressList cellRangeAddressList = new CellRangeAddressList(1, 65535, column, column);
                //  生成下拉框内容
                XSSFDataValidationConstraint constraint = (XSSFDataValidationConstraint) dataValidationHelper.createFormulaListConstraint(formula);
                XSSFDataValidation dataValidation = (XSSFDataValidation) dataValidationHelper.createValidation(constraint, cellRangeAddressList);
                //  对sheet页生效
                sheet.addValidationData(dataValidation);
            }
            else {
                //  只对(x，x)单元格有效
                CellRangeAddressList cellRangeAddressList = new CellRangeAddressList(1, 65535, column, column);
                //  生成下拉框内容
                XSSFDataValidationConstraint constraint = (XSSFDataValidationConstraint) dataValidationHelper.createExplicitListConstraint(explicitList);
                XSSFDataValidation dataValidation = (XSSFDataValidation) dataValidationHelper.createValidation(constraint, cellRangeAddressList);
                //  对sheet页生效
                sheet.addValidationData(dataValidation);
            }

        }
    }

    /**
     * firstRow 開始行號 根据此项目，默认为2(下标0开始)
     * dropListMapping 下拉内容
     */
    public static void selectHSSFList(Workbook workbook, Map<Integer, String[]> dropListMapping) {
        Sheet sheet = workbook.getSheetAt(0);
        //  生成下拉列表
        //  只对(x，x)单元格有效

        for (Integer column : dropListMapping.keySet()) {
            CellRangeAddressList cellRangeAddressList = new CellRangeAddressList(1, 65535, column, column);
            //  生成下拉框内容
            String[] explicitList = dropListMapping.get(column);
            DVConstraint dvConstraint = DVConstraint.createExplicitListConstraint(explicitList);
            HSSFDataValidation dataValidation = new HSSFDataValidation(cellRangeAddressList, dvConstraint);
            //  对sheet页生效
            sheet.addValidationData(dataValidation);
        }
    }

    /**
     * 默认的 excel 导出
     *
     * @param list         数据
     * @param pojoClass    pojo类型
     * @param fileName     文件名称
     * @param response
     * @param exportParams 导出参数
     */
    private static void defaultExport(List<?> list, Class<?> pojoClass, String fileName,
                                      HttpServletResponse response, ExportParams exportParams) throws IOException {
        Workbook workbook = ExcelExportUtil.exportExcel(exportParams, pojoClass, list);
        downLoadExcel(fileName, response, workbook);
    }

    /**
     * 默认的 excel 导出
     *
     * @param list     数据
     * @param fileName 文件名称
     * @param response
     */
    private static void defaultExport(List<Map<String, Object>> list, String fileName,
                                      HttpServletResponse response) throws IOException {
        Workbook workbook = ExcelExportUtil.exportExcel(list, ExcelType.XSSF);
        downLoadExcel(fileName, response, workbook);
    }

    /**
     * 下载
     *
     * @param fileName 文件名称
     * @param response
     * @param workbook excel数据
     */
    private static void downLoadExcel(String fileName, HttpServletResponse response, Workbook workbook) throws IOException {
        try {
            response.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/octet-stream; charset=UTF-8");
            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-Disposition", "attachment;filename="
                    + URLEncoder.encode(fileName + "." + ExcelTypeEnum.XLSX.getValue(), "UTF-8"));

            workbook.write(response.getOutputStream());
            response.flushBuffer();
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /**
     * excel 导入
     *
     * @param filePath   excel文件路径
     * @param titleRows  标题行
     * @param headerRows 表头行
     * @param pojoClass  pojo类型
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(String filePath, Integer titleRows, Integer headerRows, Class<T> pojoClass) throws IOException {
        if (StringUtils.isBlank(filePath)) {
            return null;
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        params.setKeyIndex(0);
        try {
            return ExcelImportUtil.importExcel(new File(filePath), pojoClass, params);
        } catch (NoSuchElementException e) {
            throw new IOException("模板不能为空");
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }


    /**
     * excel 导入
     *
     * @param file       excel文件
     * @param titleRows  标题行
     * @param headerRows 表头行
     * @param pojoClass  pojo类型
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(MultipartFile file, Integer titleRows, Integer headerRows, Class<T> pojoClass) throws IOException {
        return importExcel(file, titleRows, headerRows, false, pojoClass);
    }

    /**
     * excel 导入
     *
     * @param file       上传的文件
     * @param titleRows  标题行
     * @param headerRows 表头行
     * @param needVerify 是否检验excel内容
     * @param pojoClass  pojo类型
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(MultipartFile file, Integer titleRows, Integer headerRows,
                                          boolean needVerify, Class<T> pojoClass) throws IOException {
        if (file == null) {
            return null;
        }
        try {
            return importExcel(file.getInputStream(), titleRows, headerRows, needVerify, pojoClass);
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /**
     * excel 导入
     *
     * @param inputStream 文件输入流
     * @param titleRows   标题行
     * @param headerRows  表头行
     * @param needVerify  是否检验excel内容
     * @param pojoClass   pojo类型
     * @param <T>
     * @return
     */
    public static <T> List<T> importExcel(InputStream inputStream, Integer titleRows,
                                          Integer headerRows, boolean needVerify, Class<T> pojoClass) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        params.setNeedVerify(needVerify);
        params.setKeyIndex(0);
        try {
            return ExcelImportUtil.importExcel(inputStream, pojoClass, params);
        } catch (NoSuchElementException e) {
            throw new IOException("excel文件不能为空");
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }


    /**
     * excel 导入
     *
     * @param inputStream 文件输入流
     * @param titleRows   标题行
     * @param headerRows  表头行
     * @param needVerify  是否检验excel内容
     * @param verifyGroup 校验的分组
     * @param pojoClass   pojo类型
     * @param <T>
     * @return
     */
    public static <T> ExcelImportResult<T> importExcel(InputStream inputStream, Integer titleRows, Integer headerRows, boolean needVerify,
                                                       Class[] verifyGroup, Class<T> pojoClass) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ImportParams params = new ImportParams();
        params.setTitleRows(titleRows);
        params.setHeadRows(headerRows);
        params.setNeedVerify(needVerify);
        params.setKeyIndex(0);
        params.setVerifyGroup(verifyGroup);
        try {
            return ExcelImportUtil.importExcelMore(inputStream, pojoClass, params);
        } catch (NoSuchElementException e) {
            throw new IOException("excel文件不能为空");
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }


    /**
     * 获取当前Excel表头
     *
     * @param workbook
     * @param headerRowIndex
     * @param sheetIndex
     * @return
     */
    public static String[] getHeaderColumns(Workbook workbook, int headerRowIndex, int sheetIndex) {
        Sheet sheet = workbook.getSheetAt(sheetIndex);
        Row headerRow = sheet.getRow(headerRowIndex);
        short cellNum = headerRow.getLastCellNum();
        String[] headers = new String[(cellNum * 4) / 3 + 1];
        for (int i = 0; i < cellNum; i++) {
            headers[i] = headerRow.getCell(i).getStringCellValue();
        }
        return headers;
    }



    public static void formatMenu(Workbook workbook, OutputTeamSelectionModel teamSelectionModel,
                           final String dataSourceSheetName, final int columnStep, final int totalLevel) throws IOException, InvalidFormatException {
        Sheet dataSourceSheet = workbook.createSheet(dataSourceSheetName);
        workbook.setSheetHidden(workbook.getSheetIndex(dataSourceSheet), true);

        int rowId = 0;
        Row provinceRow = dataSourceSheet.createRow(rowId++);
        provinceRow.createCell(0).setCellValue("驻点");

        //获取驻点list
        for (int i = 0; i < teamSelectionModel.getCustomerMenu().size(); i++) {
            Cell provinceCell = provinceRow.createCell(i + 1);
            provinceCell.setCellValue(teamSelectionModel.getCustomerMenu().get(i));
        }

        // 将具体的数据写入到每一行中，行开头为父级区域，后面是子区域。
        for (int i = 0; i < teamSelectionModel.getFatherMenu().size(); i++) {
            String key = teamSelectionModel.getFatherMenu().get(i);
            List<String> son = teamSelectionModel.getTeamMap().get(key);
            Row row = dataSourceSheet.createRow(rowId++);
            row.createCell(0).setCellValue(key);
            for (int j = 0; j < son.size(); j++) {
                Cell cell = row.createCell(j + 1);
                cell.setCellValue(son.get(j));
            }

            // 添加名称管理器
            String range = buildRange(1, rowId, son.size());
            Name name = workbook.createName();
            //key不可重复
            name.setNameName(key);
            String formula = "area!" + range;
            name.setRefersToFormula(formula);
        }




        Sheet assetSheet = workbook.getSheetAt(0);


        //对前20行设置有效性
        for(int i = 2;i < 999;i++){
            setDataValidation("A" ,(XSSFSheet)assetSheet,i,2);
            setDataValidation("B" ,(XSSFSheet)assetSheet,i,3);
        }


        // 第一级设置DataValidation
        XSSFDataValidationHelper dvHelper = new XSSFDataValidationHelper((XSSFSheet) assetSheet);
        DataValidationConstraint firstConstraint = dvHelper.createExplicitListConstraint(teamSelectionModel.getCustomerMenu().toArray(new String[teamSelectionModel.getCustomerMenu().size()]));
        CellRangeAddressList firstRangeAddressList = new CellRangeAddressList(1, 9999, 0 + columnStep, 0 + columnStep);
        DataValidation firstDataValidation = dvHelper.createValidation(firstConstraint, firstRangeAddressList);
        firstDataValidation.setSuppressDropDownArrow(true);
        assetSheet.addValidationData(firstDataValidation);

        // 剩下的层级设置DataValidation
        for (int i = 1; i < totalLevel; i++) {
            char[] offset = new char[1];
            offset[0] = (char) ('A' + columnStep + i - 1);
            String formulaString = buildFormulaString(new String(offset), 0);
            XSSFDataValidationConstraint dvConstraint = (XSSFDataValidationConstraint) dvHelper.createFormulaListConstraint(formulaString);
            CellRangeAddressList regions = new CellRangeAddressList(1, 9999, 0 + columnStep + i, 0 + columnStep + i);
            XSSFDataValidation dataValidationList = (XSSFDataValidation) dvHelper.createValidation(dvConstraint, regions);
            dataValidationList.setSuppressDropDownArrow(true);
            assetSheet.addValidationData(dataValidationList);
        }

    }

    /**
     * 设置有效性
     * @param offset 主影响单元格所在列，即此单元格由哪个单元格影响联动
     * @param sheet
     * @param rowNum 行数
     * @param colNum 列数
     */
    public static void setDataValidation(String offset,XSSFSheet sheet, int rowNum,int colNum) {
        XSSFDataValidationHelper dvHelper = new XSSFDataValidationHelper(sheet);
        DataValidation data_validation_list;
        data_validation_list = getDataValidationByFormula(
                "INDIRECT($" + offset + (rowNum) + ")", rowNum, colNum,dvHelper);
        sheet.addValidationData(data_validation_list);
    }

    /**
     * 加载下拉列表内容
     * @param formulaString
     * @param naturalRowIndex
     * @param naturalColumnIndex
     * @param dvHelper
     * @return
     */
    private static  DataValidation getDataValidationByFormula(
            String formulaString, int naturalRowIndex, int naturalColumnIndex,XSSFDataValidationHelper dvHelper) {
        // 加载下拉列表内容
        // 举例：若formulaString = "INDIRECT($A$2)" 表示规则数据会从名称管理器中获取key与单元格 A2 值相同的数据，
        //如果A2是江苏省，那么此处就是江苏省下的市信息。
        XSSFDataValidationConstraint dvConstraint = (XSSFDataValidationConstraint) dvHelper.createFormulaListConstraint(formulaString);
        // 设置数据有效性加载在哪个单元格上。
        // 四个参数分别是：起始行、终止行、起始列、终止列
        int firstRow = naturalRowIndex -1;
        int lastRow = naturalRowIndex - 1;
        int firstCol = naturalColumnIndex - 1;
        int lastCol = naturalColumnIndex - 1;
        CellRangeAddressList regions = new CellRangeAddressList(firstRow,
                lastRow, firstCol, lastCol);
        // 数据有效性对象
        // 绑定
        XSSFDataValidation data_validation_list = (XSSFDataValidation) dvHelper.createValidation(dvConstraint, regions);
        data_validation_list.setEmptyCellAllowed(false);
        if (data_validation_list instanceof XSSFDataValidation) {
            data_validation_list.setSuppressDropDownArrow(true);
            data_validation_list.setShowErrorBox(true);
        } else {
            data_validation_list.setSuppressDropDownArrow(false);
        }
        // 设置输入信息提示信息
        data_validation_list.createPromptBox("下拉选择提示", "请使用下拉方式选择合适的值！");
        // 设置输入错误提示信息
        //data_validation_list.createErrorBox("选择错误提示", "你输入的值未在备选列表中，请下拉选择合适的值！");
        return data_validation_list;
    }


    /**
     *  构造名称管理器和数据验证及公式
     *
     * @param workbook 目标工作簿
     * @param dropDownDataSource 以父级id为key,子级名称列表为value的集合
     * @param dataSourceSheetName 作为数据源的工作表名称
     * @param columnStep 起始列的列号(以下表0为初始列)
     * @param totalLevel 总共的层级数量
     * @throws IOException
     * @throws InvalidFormatException
     */
    public static void cascade(Workbook workbook, Map<String, List<String>> dropDownDataSource,
                         final String dataSourceSheetName, final int columnStep, final int totalLevel) throws IOException, InvalidFormatException {

        Sheet dataSourceSheet = workbook.createSheet(dataSourceSheetName);
        workbook.setSheetHidden(workbook.getSheetIndex(dataSourceSheet), true);


        Row headerRow = dataSourceSheet.createRow(0);
        String[] firstValidationArray = null;
        boolean firstTime = true;
        int columnIndex = 0;
        Row firstRow = dataSourceSheet.createRow(1);
        for (int i = 1; i <= totalLevel; i++) {
            String cellValue = "";
            switch (i){
                case 1:
                    cellValue = "驻点";
                    break;
                case 2:
                    cellValue = "岗位";
                    break;
                case 3:
                    cellValue = "班组";
                    break;
            }
            firstRow.createCell(columnIndex++).setCellValue(cellValue);
        }

        // 构造名称管理器数据源
        for (String key : dropDownDataSource.keySet()) {
            Cell cell = headerRow.createCell(columnIndex);
            cell.setCellValue(key);
            if (dropDownDataSource.get(key) == null || dropDownDataSource.get(key).size() == 0) {
                continue;
            }
            ArrayList<String> values = (ArrayList) dropDownDataSource.get(key);
            if (firstTime) {
                firstValidationArray = values.toArray(new String[values.size()]);
            }
            int dataRowIndex = 1;
            for (String value : values) {
                Row row = firstTime ? dataSourceSheet.createRow(dataRowIndex) : dataSourceSheet.getRow(dataRowIndex);
                if (row == null) {
                    row = dataSourceSheet.createRow(dataRowIndex);
                }
                row.createCell(columnIndex).setCellValue(value);
                dataRowIndex++;
            }

            // 构造名称管理器
            String range = buildRange(columnIndex, 2, values.size());
            Name name = workbook.createName();
            char c = key.charAt(0);
            System.out.println(key + "============   " + c);
            name.setNameName(key);
            String formula = dataSourceSheetName + "!" + range;
            name.setRefersToFormula(formula);
            columnIndex++;
            firstTime = false;
        }


        Sheet assetSheet = workbook.getSheetAt(0);
        // 第一级设置DataValidation
        XSSFDataValidationHelper dvHelper = new XSSFDataValidationHelper((XSSFSheet) assetSheet);
        DataValidationConstraint firstConstraint = dvHelper.createExplicitListConstraint(firstValidationArray);
        CellRangeAddressList firstRangeAddressList = new CellRangeAddressList(1, 9999, 0 + columnStep, 0 + columnStep);
        DataValidation firstDataValidation = dvHelper.createValidation(firstConstraint, firstRangeAddressList);
        firstDataValidation.setSuppressDropDownArrow(true);
        assetSheet.addValidationData(firstDataValidation);

        // 剩下的层级设置DataValidation
        for (int i = 1; i < totalLevel; i++) {
            char[] offset = new char[1];
            offset[0] = (char) ('A' + columnStep + i - 1);
            String formulaString = buildFormulaString(new String(offset), 2);
            XSSFDataValidationConstraint dvConstraint = (XSSFDataValidationConstraint) dvHelper.createFormulaListConstraint(formulaString);
            CellRangeAddressList regions = new CellRangeAddressList(1, 9999, 0 + columnStep + i, 0 + columnStep + i);
            XSSFDataValidation dataValidationList = (XSSFDataValidation) dvHelper.createValidation(dvConstraint, regions);
            dataValidationList.setSuppressDropDownArrow(true);
            assetSheet.addValidationData(dataValidationList);
        }
    }

    private static String buildRange(int offset, int startRow, int rowCount) {
        char start = (char) ('A' + offset);
        return "$" + start + "$" + startRow + ":$" + start + "$" + (startRow + rowCount - 1);
    }

    private static String buildFormulaString(String offset, int rowNum) {
        return "INDIRECT($" + offset + (rowNum) + ")";
    }

    /**
     * Excel 类型枚举
     */
    enum ExcelTypeEnum {
        XLS("xls"), XLSX("xlsx");
        private String value;

        ExcelTypeEnum(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }


}