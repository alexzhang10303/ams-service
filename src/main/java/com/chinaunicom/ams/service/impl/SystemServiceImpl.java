package com.chinaunicom.ams.service.impl;

import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.poi.ValidationUtil;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.DateUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.AnnualLeaveInfoDto;
import com.chinaunicom.ams.dto.SystemInfoDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.entity.AnnualLeaveInfo;
import com.chinaunicom.ams.entity.SystemInfo;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.mapper.AnnualLeaveInfoMapper;
import com.chinaunicom.ams.mapper.SystemInfoMapper;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.AnnualLeaveModel;
import com.chinaunicom.ams.model.ImportLeaveModel;
import com.chinaunicom.ams.model.ImportUserModel;
import com.chinaunicom.ams.service.SystemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
public class SystemServiceImpl implements SystemService {


    @Autowired
    private SystemInfoMapper systemInfoMapper;

    @Autowired
    private AnnualLeaveInfoMapper annualLeaveInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;


    @Override
    public ComResult queryAnnualLeaveInfo(AnnualLeaveInfoDto annualLeaveInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AnnualLeaveModel annualLeaveModel = new AnnualLeaveModel();
        annualLeaveModel.setPage(annualLeaveInfoDto.getCurrent());
        annualLeaveModel.setPageSize(annualLeaveInfoDto.getPageSize());
        annualLeaveModel.setGroupId(annualLeaveInfoDto.getGroupId());
        annualLeaveModel.setUserName(annualLeaveInfoDto.getUserName());
        annualLeaveModel.setHrNo(annualLeaveInfoDto.getHrNo());
        annualLeaveModel.setYear(annualLeaveInfoDto.getYear());
        annualLeaveModel.setStatus(annualLeaveInfoDto.getStatus());
        result.setData(annualLeaveInfoMapper.selectByCondition(annualLeaveModel));

        return result;
    }

    @Override
    public ComResult editAnnualLeaveInfo(AnnualLeaveInfoDto annualLeaveInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();

        AnnualLeaveInfo annualLeaveInfo = new AnnualLeaveInfo();
        annualLeaveInfo.setId(annualLeaveInfoDto.getId());
        annualLeaveInfo.setYear(annualLeaveInfoDto.getYear());
        annualLeaveInfo.setAnnualLeave(new BigDecimal(annualLeaveInfoDto.getAnnualLeave()));
        annualLeaveInfo.setUsedCount(new BigDecimal(annualLeaveInfoDto.getUsedCount()));
        if (annualLeaveInfoDto.getExpiringDate() != null && !annualLeaveInfoDto.getExpiringDate().isEmpty()) {
            annualLeaveInfo.setExpiringDate(DateUtil.formatStringToLocalDate(annualLeaveInfoDto.getExpiringDate(), DatetimePattern.CHINA_FORMAT_DAY1));
        }
        annualLeaveInfo.setStatus(annualLeaveInfoDto.getStatus());

        if (annualLeaveInfoMapper.updateByPrimaryKeySelective(annualLeaveInfo) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.edit_annual_failed.code);
            result.setMessage(ResultCode.edit_annual_failed.message);
        }

        return result;
    }

    @Override
    public ComResult importAnnualLeaveInfo(MultipartFile file) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("导入成功!");
        try {
            ExcelImportResult<ImportLeaveModel> importResult = EasyPoiUtils.importExcel(file.getInputStream(),
                    0, 1, true, new Class[]{ValidGroup.ImportAnnalLeave.class}, ImportLeaveModel.class);

            // 获取导入的表头进行验证
            String[] headerColumns = EasyPoiUtils.getHeaderColumns(importResult.getWorkbook(), 0, 0);
            List errorHeader = new ArrayList();
            Set<String> headerNames = ValidationUtil.getExcelAnnotation(ImportLeaveModel.class);
            for (String headerColumn : headerColumns) {
                if (!StringUtils.isNull(headerColumn) && !headerNames.contains(headerColumn)) {
                    errorHeader.add(headerColumn);
                }
            }
            if (!errorHeader.isEmpty()) {
                resultBuilder
                        .success(false)
                        .code(ResultCode.batch_annual_failed.code)
                        .message("无效的表头 [" + String.join(",", errorHeader) + "]");
                return resultBuilder.build();
            }

            if (ObjectUtils.isEmpty(importResult.getList()) && ObjectUtils.isEmpty(importResult.getFailList())) {
                resultBuilder.success(false).code(ResultCode.batch_annual_failed.code).message("导入文件内容为空！");
            } else if (importResult.isVerifyFail()) {
                // 验证失败: 获取第一行的
                String validateErrMsg = ValidationUtil.getValidateErrMsg(ImportLeaveModel.class, importResult.getFailList().get(0).getErrorMsg());
                resultBuilder
                        .success(false)
                        .code(ResultCode.batch_annual_failed.code)
                        .message(validateErrMsg);
            } else {
                List<AnnualLeaveInfo> list = new ArrayList<>();
                for (ImportLeaveModel leave : importResult.getList()) {

                    AnnualLeaveInfo annualLeaveInfo = new AnnualLeaveInfo();
                    annualLeaveInfo.setUserId(userInfoMapper.selectUserIdByHrNo(leave.getHrNo()).get(0));
                    annualLeaveInfo.setYear(leave.getYear());
                    annualLeaveInfo.setAnnualLeave(new BigDecimal(Long.parseLong(leave.getAnnualLeave()) * 8L));
                    annualLeaveInfo.setUsedCount(new BigDecimal(0.0));
                    annualLeaveInfo.setStatus(Constants.AnnualLeaveStatus.AVAIALBLE_ANNUAL.code);
                    annualLeaveInfo.setExpiringDate(DateUtil.formatStringToLocalDate(leave.getExpiringDate(), DatetimePattern.CHINA_FORMAT_DAY1));

                    //验证是否已存在同一用户、同一年度的年假信息
                    if (annualLeaveInfoMapper.checkByUserIdAndYear(annualLeaveInfo.getUserId(), annualLeaveInfo.getYear()) > 0) {
                        resultBuilder.success(false).code(ResultCode.batch_annual_failed.code).message("用户 [" + leave.getHrNo() + "]已存在[" + leave.getYear() + "]年度年假信息！");
                        return resultBuilder.build();
                    } else {
                        list.add(annualLeaveInfo);
                    }
                }
                int count = annualLeaveInfoMapper.insertBatch(list);
                if (count <= 0) {
                    resultBuilder.success(false).code(ResultCode.batch_annual_failed.code).message(ResultCode.batch_annual_failed.message);
                } else {
                    resultBuilder.data(count);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultBuilder.success(false).code(ResultCode.batch_annual_failed.code).message(ResultCode.batch_annual_failed.message);
        }

        return resultBuilder.build();
    }

    @Override
    public ComResult querySystemParam(SystemInfoDto systemInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(systemInfoMapper.selectAll().get(0));
        return result;
    }

    @Override
    public ComResult editSystemParam(SystemInfoDto systemInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("更新成功!").build();
        SystemInfo systemInfo = systemInfoMapper.selectAll().get(0);
        systemInfo.setRadius(systemInfoDto.getRadius());
        systemInfo.setDutyLeadTimeMinute(systemInfoDto.getDutyLeadTimeMinute());
        systemInfo.setEffectiveRadius(systemInfoDto.getEffectiveRadius());
        systemInfo.setUploadStepMinute(systemInfoDto.getUploadStepMinute());
        systemInfo.setNeedLiving(systemInfoDto.getNeedLiving());

        if (systemInfoMapper.updateByPrimaryKeySelective(systemInfo) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.edit_system_failed.code);
            result.setMessage(ResultCode.edit_system_failed.message);
        }

        return result;
    }
}
