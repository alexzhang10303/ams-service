package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.TeamDto;
import org.springframework.stereotype.Repository;

public interface SelectionService {

    /**
     * 查询组织层级信息
     * @param
     * @return
     */
    ComResult queryGroupLevel();

    /**
     * 查询组织信息
     * @param
     * @return
     */
    ComResult queryGroupInfo();

    /**
     * 查询假别
     * @param
     * @return
     */
    ComResult queryLeaveType();

    /**
     * 查询职级
     * @param
     * @return
     */
    ComResult queryHrLeaveType();

    /**
     * 查询排班确认状态
     * @param
     * @return
     */
    ComResult queryTeamConfirmStatus();


    /**
     * 查询考勤确认状态
     * @param
     * @return
     */
    ComResult queryAttendanceConfirmStatus();

    /**
     * 查询排班类型
     * @param
     * @return
     */
    ComResult queryAttendanceRecordType();

    /**
     * 查询可用驻点信息
     * @param
     * @return
     */
    ComResult queryCustomer(CustomerDto customerDto);

    /**
     * 查询可用驻点信息
     * @param
     * @return
     */
    ComResult queryStation(StationDto stationDto);

    /**
     * 查询可用驻点信息
     * @param
     * @return
     */
    ComResult queryTeam(TeamDto teamDto);
}
