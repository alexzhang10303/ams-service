package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.*;
import io.swagger.annotations.ApiOperation;
import org.apache.catalina.realm.CombinedRealm;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface AttendanceService {
    /**
     * 查询待审批的假单
     */
    ComResult listLeave(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 获取假单详细信息
     */
    ComResult queryLeave(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 审批假单（同意/不同意）
     */
    ComResult approveLeave(LeaveRecordInfoDto leaveRecordInfoDto);


    /**
     * 总体出勤情况查询
     * @param
     */
    ComResult attendanceList(UserDto userDto);

    /**
     * 个人出勤情况查询(单天)
     * @return
     */

    ComResult attendanceQueryByDay(UserDto userDto);

    /**
     * 个人出勤情况查询(汇总)
     * @return
     */
    ComResult attendanceQueryByTotal(UserDto userDto);

    /**
     * 考勤班次对应点位轨迹
     * @param attendanceRecordInfoDto
     * @return
     */
    ComResult attendanceRealTimeQuery(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 考勤确认查询
     * @return
     */

    ComResult attendanceConfirmQuery(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 考勤确认
     * @return
     */

    ComResult attendanceConfirm(AttendanceRecordInfoDto attendanceRecordInfoDto);

    /**
     * 导出出勤情况
     * @return
     */
    ComResult outputAttendance();

    /**
     * 查询在岗保安人员
     * @param
     * @return
     */

    ComResult onguardSecurityQuery(UserDto userDto);


    /**
     * 随机考勤
     * @return
     */
    ComResult randomAttendance(RandomRecordInfoDto randomRecordInfoDto);

    /**
     * 查询抽检结果和详情
     * @return
     */
    ComResult randomQuery(RandomRecordInfoDto randomRecordInfoDto);
}
