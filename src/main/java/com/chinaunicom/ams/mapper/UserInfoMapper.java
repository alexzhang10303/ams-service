package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.result.ParamMap;
import com.chinaunicom.ams.dto.AttendanceRecordInfoDto;
import com.chinaunicom.ams.dto.ChangeRecordInfoDto;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.model.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserInfoMapper extends BaseMapper<UserInfo> {

    /**
     * 查询有效用户
     */
    List<UserInfo> selectEffectiveUserByLoginNo(@Param("loginNo")String loginNo);

    /**
     * 查询月度请假信息1
     */
    List<UserModel> selectGroupInfo(@Param("groupId")Long groupId);

    /**
     * 查询月度请假信息2
     */
    List<UserModel> selectMonthLeaveInfo(@Param("user") UserModel user,@Param("groupId")Long groupId);

    /**
     * 查询月度请假信息3-员工详细请假时长
     */
    List<UserModel> selectUserLeaveInfo(@Param("user") UserModel user,@Param("groupId")Long groupId);

    /**
     * 查询离岗人员信息
     */
    List<UserModel> selectDepartUsers(@Param("groupId")Long groupId);

    /**
     * 通过hr_no
     */
    List<Long> selectUserIdByHrNo(@Param("hrNo") String hrNo);

    /**
     * 通过hr_no、userName查询user_id
     */
    List<Long> selectUserIdByHrNoAndName(@Param("hrNo") String hrNo,@Param("userName")String userName);

    /**
     * 查询驻点下面在岗人员信息列表
     */
    List<StationUserModel> selectUserForStation(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询实时在岗人数
     */
    Long selectRealTimeOnGuardCount(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询总人数
     */
    Long selectTotalCount();

    /**
     * 查询今日出勤人数
     */
    Long selectOnDutyCount(@Param("bs") BigScreenModel bigScreenModel);

    Long selectDisDutyCount(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询在岗点位
     */
    Long selectOnGuardCustomerCount(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询今日请假人数
     */
    Long selectLeaveCount(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询今日加班人数
     */
    Long selectOverTimeCount(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询驻点人数
     */
    List<CustomerModel> statisticsByCustomer(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 查询岗位人数
     */
    List<StationInfoModel> statisticsByStation(@Param("bs") BigScreenModel bigScreenModel);

    /**
     * 总体出勤信息查询
     */
    IPageInfo<UserModel> onDutyStatistics(@Param("user") UserModel user);

    /**
     * 个人出勤详情
     */
    IPageInfo<UserModel> personelOnDutyStatistics(@Param("user") UserModel user);

    /**
     * 个人出勤工时情况（含请假）
     */
    UserModel getAttendanceStatistics(@Param("user") UserModel user);

    /**
     * 个人出勤日期情况
     */
    List<String> getAttendanceDateList(@Param("user") UserModel user);
    /**
     * 个人异常日期情况
     */
    List<String> getErrorDateList(@Param("user") UserModel user);
    /**
     * 个人请假日期情况
     */
    List<String> getLeaveDateList(@Param("user") UserModel user);

    /**
     * 查询在岗人员
     */
    IPageInfo<UserModel> getOnGuardUserList(@Param("user") UserModel user);

    /**
     * 根据排班日期获取所有人员并标记当天当班次是否空闲
     */
    IPageInfo<UserModel> getScheduleUserList(@Param("team") TeamInfoModel model);

    /**
     * 获取排班人员列表
     */
    IPageInfo<UserModel> getUserList(@Param("attendance") AttendanceRecordModel attendanceModel);

    IPageInfo<UserModel> selectByCondition(@Param("user") UserModel user);

    List<UserModel> queryLoginInfoByUserId(@Param("userId") Long userId);

    Long isAppShiftAdmin(@Param("userId")Long userId);

    /**
     * 根据排班id获取当班次空闲人员
     * @param changeRecord
     * @return
     */
    IPageInfo<UserModel> selectByChangeRecordId(@Param("changeRecord") ChangeRecordModel changeRecord);

    IPageInfo<UserModel> selectChangeUserListByTime(ParamMap map);

    IPageInfo<UserModel> selectFreeUserByTeamIdAndDate(@Param("team") AttendanceRecordModel team);

    /**
     * 批量插入用戶
     *
     * @param list
     * @return
     */
    int insertBatch(@Param("list") List<UserInfo> list);

    /**
     * 根据登录名修改密码
     *
     * @param user
     * @return
     */
    int updatePwdByLoginNo(@Param("user")UserInfo user);

    /**
     * 根据登录名查询手机
     *
     * @param loginNo
     * @return
     */
    String selectPhoneNoByLoginNo(@Param("loginNo")String loginNo);

    /**
     * 查询个人驻点履历
     *
     * @param userId
     * @return
     */
    List<UserStationDetailModel> selectStationDetails(@Param("userId")Long userId);

    /**
     * 根据用户名查询用户信息
     * @param userName
     * @return
     */
    List<UserModel> selectUserInfoByName(@Param("userName") String userName);
    /**
     * 根据身份证号查询用户是否存在
     * @return
     */
    Long selectUserInfoByIdCard(@Param("idCard") String idCard);

    /**
     * 大屏--查询当日排班总人数
     * @return
     */
    Long selectTotalAttendanceUserCount(@Param("bs")BigScreenModel bs);

    /**
     * 大屏--查询当日station明细
     * @return
     */
    List<BigScreenCustomerModel> selectBigScreenStationDetail(@Param("bs")BigScreenModel bs);

    /**
     * 查询出勤报表
     * @return
     */
    List<UserModel> selectAttendanceReport(@Param("user")UserModel user);
}