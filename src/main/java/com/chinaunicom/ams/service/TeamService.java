package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.AttendanceRecordInfoDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.TeamDto;
import com.chinaunicom.ams.model.OutputTeamSelectionModel;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;


public interface TeamService {
    /**
     * 班组信息新增人员列表查询
     * @param teamDto
     * @return
     */
    ComResult userList(TeamDto teamDto);

    /**
     * 个人排班信息统计
     */
    ComResult userAttendanceList(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 班组信息统计
     */
    ComResult attendanceStatistics(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 新增班组信息
     * @param teamDto
     * @return
     */
    ComResult addTeamInfo(TeamDto teamDto);

    /**
     * 编辑班组信息
     * @param teamDto
     * @return
     */
    ComResult editTeam(TeamDto teamDto);

    /**
     * 查询班组信息
     * @param teamDto
     * @return
     */
    ComResult queryTeamInfo(TeamDto teamDto);

    /**
     * 查询班组信息列表
     * @param teamDto
     * @return
     */
    ComResult listTeamInfo(TeamDto teamDto);

    /**
     * 删除班组节点
     * @param teamDto
     * @return
     */
    ComResult deleteTeam(TeamDto teamDto);

    /**
     * 移除排班信息
     */
    ComResult deleteAttendanceInfo(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 排班预览查询
     */
    ComResult scheduleQuery(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 排班确认
     */
    ComResult scheduleConfirm(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 排班
     */
    ComResult scheduling(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 手动调班
     */
    ComResult changeShift(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 批量上传排班
     */
    ComResult scheduleBatchImport(String month,MultipartFile file);

    /**
     * 删除排班
     */
    ComResult scheduleDelete(AttendanceRecordInfoDto attendanceRecordInfoDto);


    Map<String, List<String>> getTeamSheetTemp();


    OutputTeamSelectionModel teamSheet();


    ComResult queryTeamByDay(AttendanceRecordInfoDto attendanceRecordInfoDto);

    ComResult queryTeamByTotal(AttendanceRecordInfoDto attendanceRecordInfoDto);
}
