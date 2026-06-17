package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.result.ParamMap;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.entity.AttendanceRecordInfo;
import com.chinaunicom.ams.entity.UserMsgInfo;
import com.chinaunicom.ams.model.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Repository
public interface AttendanceRecordInfoMapper extends BaseMapper<AttendanceRecordInfo> {
    /**
     * 驻点报表查询
     */
    List<AttendanceRecordModel> stationExcelQuery(@Param("user")UserDto user,@Param("groupId")Long groupId);
    /**
     * user_msg插入
     */
    int insertUserMsg(@Param("list") List<UserMsgInfo> list);

    /**
     * 考勤预览查询
     */
    IPageInfo<AttendanceRecordModel> attendanceConfirmQuery(@Param("attendance") AttendanceRecordModel model,@Param("groupId")Long groupId);

    /**
     * 更新排班状态
     */
    int updateAttendanceConfirmStatus(@Param("list") List<Long> list,@Param("batchNo") String batchNo);

    /**
     * 考勤下发清单查询
     */
    List<AttendanceRecordInfo> selectAttendanceConfirmList(@Param("attendance")AttendanceRecordModel attendance,@Param("groupId")Long groupId);

    /**
     * 根据id删除排班信息
     */
    int deleteShiftById(@Param("id")Long id);

    /**
     * 排班预览查询
     */
    IPageInfo<AttendanceRecordModel> scheduleQuery(@Param("attendance") AttendanceRecordModel model);

    /**
     * 排班下发清单查询
     */
    IPageInfo<AttendanceRecordInfo> selectTeamConfirmList(@Param("attendance")AttendanceRecordModel attendance,@Param("groupId")Long groupId);

    /**
     * App排班下发清单查询
     */
    IPageInfo<AttendanceRecordModel> selectAppTeamConfirmList(@Param("attendance")AttendanceRecordModel attendance);


    /**
     * 更新排班状态
     */
    int updateTeamConfirmStatus(@Param("list") List<Long> list,@Param("batchNo") String batchNo);

    /**
     * 通过考勤周期和userID获取详细出勤信息
     */
    List<AttendanceRecordModel> getPersonalAtten(@Param("user") UserModel user);

    /**
     * 获取驻点总数
     */
    Long getTotalCustomer(@Param("attendance") AttendanceRecordModel attendanceModel);

    /**
     * 获取岗位总数
     */
    Long getTotalStation(@Param("attendance") AttendanceRecordModel attendanceModel);

    /**
     * 获取班组总数
     */
    Long getTotalTeam(@Param("attendance") AttendanceRecordModel attendanceModel);

    /**
     * 获取人员总数
     */
    Long getTotalUser(@Param("attendance") AttendanceRecordModel attendanceModel);

    /**
     * 获取个人排班信息列表
     */
    IPageInfo<AttendanceRecordModel> listUserAttendance(@Param("attendance") AttendanceRecordModel attendanceRecordModel,@Param("groupId")Long groupId);

    IPageInfo<AttendanceRecordModel> selectTeamInfoByDay(@Param("attendance")AttendanceRecordModel attendanceRecordModel);


    ParamMap<String,Long> selectCurrentShiftTimestamp(@Param("shiftId")Long shiftId);

    /**
     * 获取排班日期
     */
    List<AttendanceRecordInfo> selectTeamDateByUserId(@Param("userId") Long userId);

    /**
     * 获取排班日期
     */
    List<String> selectTeamDateByUserIdAndDate(@Param("attendance") AttendanceRecordModel attendanceRecordModel);


    /**
     * 排班导入
     */
    int insertBatch(@Param("list") List<AttendanceRecordInfo> list);

    /**
     * 考勤打卡(上班)
     *
     * @param attendance
     * @return
     */
    int updateOnDutyInfoByUserId(@Param("attendance") AppAttendanceModel attendance);

    /**
     * 考勤打卡(下班)
     *
     * @param attendance
     * @return
     */
    int updateOffDutyInfoByUserId(@Param("attendance") AppAttendanceModel attendance);

    /**
     * 查询App当前排班信息
     *
     * @param shift
     * @return
     */
    IPageInfo<AppShiftModel> queryByTeamIdAndDate(@Param("shift") AppShiftModel shift);


    /**
     * 查询App排班信息
     *
     * @param shift
     * @return
     */
    IPageInfo<AppShiftModel> selectAppShiftInfoByCondition(@Param("shift") AppShiftModel shift);

    List<AppShiftModel> selectTotalAppShiftInfoByCondition(@Param("shift") AppShiftModel shift);

    IPageInfo<AppShiftModel> selectNeedChangeShiftList(@Param("shift") AppShiftModel shift);

    /**
     * 查询App排班batchNo
     *
     * @param list
     * @return
     */
    List<String> selectTeamBatchNo(@Param("list")List<Long> list);

    /**
     * 查询App考勤batchNo
     *
     * @param list
     * @return
     */
    List<String> selectAttendanceBatchNo(@Param("list")List<Long> list);

    /**
     * 查询是否有用户的排班信息
     *
     * @param userId
     * @return
     */
    Long selectCountByUserId(@Param("userId")Long userId);

    /**
     * 根据调班单中的假单ID查询App排班信息
     *
     * @param leaveId
     * @return
     */
    List<AppShiftModel> selectByLeaveRecordId(@Param("leaveId")Long leaveId);

    /**
     * 查询App考勤信息
     *
     * @param attendance
     * @return
     */
    AppAttendanceModel selectAppAttendanceTotalByCondition(@Param("attendance") AppShiftModel attendance);

    /**
     * 确认App排班信息
     *
     * @param list
     * @param status
     * @return
     */
    int updateShiftConfirmStatusById(@Param("list") List<Long> list, @Param("status") Long status);

    /**
     * 确认App考勤信息
     *
     * @param list
     * @param status
     * @return
     */
    int updateAttendanceConfirmStatusById(@Param("list") List<Long> list, @Param("status") Long status);

    /**
     * 查询未更新的考勤状态
     *
     * @return
     */
    long selectCountByUnUpdateStatus();

    /**
     * 定时更新考勤状态
     *
     * @return
     */
    int updateAttendanceStatus();

    List<CustomerModel> selectCustomerSheet();

    List<StationInfoModel> selectStationSheet(@Param("customerId")Long customerId);

    List<TeamInfoModel> selectTeamSheet(@Param("stationId")Long stationId);

    List<GroupInfoModel> selectGroupSheet();

    List<HrLevelModel> selectHrLevelSheet();

    List<ExportAttendanceTeamModel> selectAttendanceTeamReport(@Param("user")UserModel user);
}