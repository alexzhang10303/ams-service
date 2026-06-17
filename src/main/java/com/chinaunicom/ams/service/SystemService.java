package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.AnnualLeaveInfoDto;
import com.chinaunicom.ams.dto.SystemInfoDto;
import org.springframework.web.multipart.MultipartFile;


public interface SystemService {

    /**
     * 查询年假信息
     * @param annualLeaveInfoDto
     * @return
     */
    ComResult queryAnnualLeaveInfo(AnnualLeaveInfoDto annualLeaveInfoDto);

    /**
     * 编辑年假信息
     * @param annualLeaveInfoDto
     * @return
     */
    ComResult editAnnualLeaveInfo(AnnualLeaveInfoDto annualLeaveInfoDto);

    /**
     * 批量导入年假
     * @param file
     * @return
     */
    ComResult importAnnualLeaveInfo(MultipartFile file);

    /**
     * 查询系统信息
     * @param
     * @return
     */
    ComResult querySystemParam(SystemInfoDto systemInfoDto);

    /**
     * 修改系统信息
     * @param
     * @return
     */
    ComResult editSystemParam(SystemInfoDto systemInfoDto);

}
