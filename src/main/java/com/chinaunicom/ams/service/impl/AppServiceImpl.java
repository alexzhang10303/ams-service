package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ParamMap;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.springconfig.AliyunOssConfig;
import com.chinaunicom.ams.common.util.*;
import com.chinaunicom.ams.dto.*;
import com.chinaunicom.ams.entity.*;
import com.chinaunicom.ams.mapper.*;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.*;
import com.chinaunicom.ams.thirdpary.aliyun.compose.AliyunSms;
import com.chinaunicom.ams.thirdpary.baidu.compose.BaiduFaceCompose;
import com.chinaunicom.ams.thirdpary.baidu.dto.FaceMatchDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

import static com.chinaunicom.ams.common.util.StringUtils.getBatchNo;


@Slf4j
@Service
public class AppServiceImpl implements AppService {


    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private UserService userService;

    @Resource
    private OssUtil ossUtil;

    @Resource
    private AliyunSms aliyunSms;

    @Resource
    private BaiduFaceCompose baiduFaceCompose;

    @Resource
    private AliyunOssConfig aliyunOssConfig;

    @Autowired
    private AppLoginInfoMapper appLoginInfoMapper;

    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;

    @Autowired
    private AnnualLeaveInfoMapper annualLeaveInfoMapper;

    @Autowired
    private GroupInfoMapper groupInfoMapper;

    @Autowired
    private UserMsgInfoMapper userMsgInfoMapper;

    @Autowired
    private RealTimeRecordInfoMapper realTimeRecordInfoMapper;

    @Autowired
    private RandomRecordInfoMapper randomRecordInfoMapper;

    @Autowired
    private LeaveTypeInfoMapper leaveTypeInfoMapper;

    @Autowired
    private LeaveRecordInfoMapper leaveRecordInfoMapper;

    @Autowired
    private ChangeRecordInfoMapper changeRecordInfoMapper;

    @Autowired
    private TeamInfoMapper teamInfoMapper;

    @Autowired
    private SystemInfoMapper systemInfoMapper;

    @Autowired
    private AppVersionInfoMapper appVersionInfoMapper;

    @Resource
    private DataService dataService;

    @Resource
    private SelectionService selectionService;

    @Resource
    private TeamService teamService;

    @Override
    public ComResult currentUser() {
        ComResult<Object> result = ComResult.builder().success(true).message("获取成功!").build();
        Map<String, Object> data = new HashMap<>();
        // 判断当前的token是否在数据库存在
        String currentToken = JwtTokenUtil.getToken();
        if (currentToken == null || "".equals(currentToken)) {
            result.setSuccess(false);
            result.setCode(ResultCode.not_login.code);
            result.setMessage(ResultCode.not_login.message);
            return result;
        }
        AppLoginInfo appLoginInfo = appLoginInfoMapper.selectByUserId(JwtTokenUtil.getGlobalUserId());
        if (currentToken.equals(appLoginInfo.getAppToken())) {
            List<UserModel> userModels = userInfoMapper.queryLoginInfoByUserId(JwtTokenUtil.getGlobalUserId());
            UserModel currentUserModel = userModels.get(0);
            data.put("currentUser", currentUserModel);
            //data.put("unConfirmShiftCount", userMsgInfoMapper.selectUnConfirmCount(JwtTokenUtil.getGlobalUserId(), Constants.MsgType.TEAM.code));
            //data.put("unConfirmAttendanceCount", userMsgInfoMapper.selectUnConfirmCount(JwtTokenUtil.getGlobalUserId(), Constants.MsgType.ATTENDANCE.code));
            //是否可操作排班功能：1-可以，2-不可以
            data.put("isShiftAdmin", userInfoMapper.isAppShiftAdmin(JwtTokenUtil.getGlobalUserId()) == null ? 2 : 1);
            result.setData(data);

            //更新最后登录当前时间
            appLoginInfo.setLastLoginDate(LocalDateTime.now());
            appLoginInfoMapper.updateByPrimaryKeySelective(appLoginInfo);

        } else {
            result.setSuccess(false);
            result.setCode(ResultCode.already_login.code);
            result.setMessage(ResultCode.already_login.message);
        }
        return result;
    }


    @Override
    public ComResult currentSetting() {
        ComResult<Object> result = ComResult.builder().success(true).message("获取成功!").build();
        Map<String, Object> data = new HashMap<>();

        SystemInfo systemInfo = systemInfoMapper.selectAll().get(0);

        data.put("currentRadius", systemInfo.getRadius());
        data.put("onDutyLeadTimeMinute", systemInfo.getDutyLeadTimeMinute());
        data.put("uploadStepMinute", systemInfo.getUploadStepMinute());
        data.put("needLiving", systemInfo.getNeedLiving());
        result.setData(data);
        return result;
    }

    @Override
    public ComResult login(UserDto userDto) {
        ComResult<Object> result = userService.login(userDto);
        //登录成功，则账号状态一定是 开启
        if (result.isSuccess()) {
            Map<String, Object> map = (HashMap) result.getData();

            AppLoginInfo appLoginInfo = appLoginInfoMapper.selectByLoginNo(userDto.getLoginNo());

            //判断是否激活App账号
            if (appLoginInfo != null && appLoginInfo.getId() > 0) {

                appLoginInfo.setMobileOs(userDto.getMobileOS());
                appLoginInfo.setDeviceNo(userDto.getDeviceNo());
                appLoginInfo.setAppToken((String) map.get("token"));
                appLoginInfo.setLastLoginDate(LocalDateTime.now());
                if (appLoginInfoMapper.updateByPrimaryKeySelective(appLoginInfo) <= 0) {
                    result.setSuccess(false);
                    result.setCode(ResultCode.login_failed.code);
                    result.setMessage(ResultCode.login_failed.message);
                }

                //未上传照片需先上传照片完成激活
                if (appLoginInfo.getImageUrl() == null || appLoginInfo.getImageUrl().isEmpty()) {
                    result.setSuccess(false);
                    result.setCode(ResultCode.first_login.code);
                    result.setMessage(ResultCode.first_login.message);
                }
            } else {
                appLoginInfo = new AppLoginInfo();
                appLoginInfo.setUserId(((UserInfo) map.get("userInfo")).getId());
                appLoginInfo.setMobileOs(userDto.getMobileOS());
                appLoginInfo.setDeviceNo(userDto.getDeviceNo());
                appLoginInfo.setAppToken((String) map.get("token"));
                appLoginInfo.setLastLoginDate(LocalDateTime.now());

                if (appLoginInfoMapper.insertSelective(appLoginInfo) == 1) {
                    result.setSuccess(false);
                    result.setCode(ResultCode.first_login.code);
                    result.setMessage(ResultCode.first_login.message);
                } else {
                    result.setSuccess(false);
                    result.setCode(ResultCode.login_failed.code);
                    result.setMessage(ResultCode.login_failed.message);
                }
            }
        }
        return result;
    }

    @Override
    public ComResult updateMsgId(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();
        AppLoginInfo appLoginInfo = new AppLoginInfo();
        appLoginInfo.setUserId(userDto.getId());
        appLoginInfo.setMsgId(userDto.getMsgId());
        if (appLoginInfoMapper.updateMsgIDByUserId(appLoginInfo) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.msg_id_update_failed.code);
            result.setMessage(ResultCode.msg_id_update_failed.message);
        }
        return result;
    }

    @Override
    public ComResult resetPwd(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();
        if (appLoginInfoMapper.checkCAPTCHA(userDto.getLoginNo(), userDto.getCAPTCHA()) == 1) {
            UserInfo userInfo = new UserInfo();
            userInfo.setLoginNo(userDto.getLoginNo());
            userInfo.setPassword(EncodeUtil.MD5_encrypt16(userDto.getNewPassword()));
            if (userInfoMapper.updatePwdByLoginNo(userInfo) != 1) {
                result.setSuccess(false);
                result.setCode(ResultCode.reset_pwd_failed.code);
                result.setMessage(ResultCode.reset_pwd_failed.message);
            }
        } else {
            result.setSuccess(false);
            result.setCode(ResultCode.code_expire.code);
            result.setMessage(ResultCode.code_expire.message);
        }
        return result;
    }

    @Override
    public ComResult editPwd(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();
        UserInfo userInfo = new UserInfo();
        userInfo.setId(JwtTokenUtil.getGlobalUserId());
        userInfo.setPassword(EncodeUtil.MD5_encrypt16(userDto.getNewPassword()));
        //更新密码&清空当前token
        if (userInfoMapper.updateByPrimaryKeySelective(userInfo) != 1 || appLoginInfoMapper.updateTokenByUserId(JwtTokenUtil.getGlobalUserId()) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.reset_pwd_failed.code);
            result.setMessage(ResultCode.reset_pwd_failed.message);
        }
        return result;
    }

    @Override
    public ComResult sendCAPTCHA(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("发送成功!").build();
        String captcha = String.format("%05d", new Random().nextInt(99999));
        if (!Constants.IS_DEBUG && !(aliyunSms.sendCaptchaSms(captcha, userInfoMapper.selectPhoneNoByLoginNo(userDto.getLoginNo()))).isSuccess()) {
            result.setSuccess(false);
            result.setCode(ResultCode.send_code_failed.code);
            result.setMessage(ResultCode.send_code_failed.message);
            return result;
        }
        if (appLoginInfoMapper.updateCaptchaByLoginNo(captcha, 5L, userDto.getLoginNo()) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.update_code_failed.code);
            result.setMessage(ResultCode.update_code_failed.message);
        }

        return result;
    }

    @Override
    public ComResult version(VersionDto versionDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("校验成功!").build();

        AppVersionInfo appVersionInfo = appVersionInfoMapper.queryNewBuild(versionDto.getMobileOS());
        if (appVersionInfo != null && appVersionInfo.getBuild() > versionDto.getReleaseId()) {
            result.setSuccess(false);

            if (appVersionInfo.getIsCompelUpdate().equals(Constants.AppUpdateStatus.COMPEL.code)) {
                result.setCode(ResultCode.version_check_failed_compel.code);
                result.setMessage(ResultCode.version_check_failed_compel.message);
            } else if (appVersionInfo.getIsCompelUpdate().equals(Constants.AppUpdateStatus.UN_COMPEL.code)) {
                result.setCode(ResultCode.version_check_failed_un_compel.code);
                result.setMessage(ResultCode.version_check_failed_un_compel.message);
            }
            //固定配置-无google框架App
            else if (appVersionInfo.getBuild().equals(0L) && versionDto.getMobileOS().equals(3L)) {
                result.setCode(ResultCode.version_check_failed_error_os.code);
                result.setMessage(ResultCode.version_check_failed_error_os.message);
            }

            result.setData(appVersionInfo);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult chockIn(AttendanceRecordInfoDto attendanceInfoDto) throws IOException {
        ComResult<Object> result = ComResult.builder().success(true).message("打卡成功!").build();
        AppLoginInfo appLoginInfo = appLoginInfoMapper.selectByUserId(JwtTokenUtil.getGlobalUserId());
        AppAttendanceModel appAttendanceModel = new AppAttendanceModel();
        appAttendanceModel.setId(attendanceInfoDto.getShiftInfoId());
        appAttendanceModel.setUserId(JwtTokenUtil.getGlobalUserId());

        //验证是否上传过人脸识别底片
        if (appLoginInfo.getImageUrl() == null || appLoginInfo.getImageUrl().isEmpty()) {
            result.setSuccess(false);
            result.setCode(ResultCode.image_check_failed.code);
            result.setMessage(ResultCode.image_check_failed.message);
            return result;
        }

        //验证有效打卡半径是否与系统一致
        if (!attendanceInfoDto.getCurrentRadius().equals(systemInfoMapper.selectAll().get(0).getRadius())) {
            result.setSuccess(false);
            result.setCode(ResultCode.radius_check_failed.code);
            result.setMessage(ResultCode.radius_check_failed.message);
            return result;
        }

        //验证打卡终端日期是否与后台一致
        if (!LocalDate.now().equals(DateUtil.formatStringToLocalDate(attendanceInfoDto.getTeamDateStr(), DatetimePattern.CHINA_FORMAT_DATETIME1))) {
            result.setSuccess(false);
            result.setCode(ResultCode.date_check_failed.code);
            result.setMessage(ResultCode.date_check_failed.message);
            return result;
        }

        //验证是否本人
        ComResult<FaceMatchDto> faceMatchDtoComResult = baiduFaceCompose.faceMathch(Base64.decodeBase64(attendanceInfoDto.getImage()),
                getUserFaceImage(JwtTokenUtil.getGlobalUserId()));
        if (!faceMatchDtoComResult.isSuccess() || faceMatchDtoComResult.getData().getScore() < baiduFaceCompose.getScale()) {
            result.setSuccess(false);
            result.setCode(ResultCode.check_failed.code);
            result.setMessage(ResultCode.check_failed.message);
            return result;
        }

        //根据上下班标志记录经纬度
        if (attendanceInfoDto.getOnDutyStatus() != null && attendanceInfoDto.getOnDutyStatus() > 0) {
            appAttendanceModel.setOnDutyStatus(getDutyStatus(attendanceInfoDto.getOnDutyStatus(), attendanceRecordInfoMapper.selectByPrimaryKey(attendanceInfoDto.getShiftInfoId()).getTeamId(), DateUtil.formatStringToLocalDate(attendanceInfoDto.getTeamDateStr(), DatetimePattern.CHINA_FORMAT_DATETIME1), Constants.DutyType.ON_DUTY.code));
            appAttendanceModel.setOnDutyLongitude(attendanceInfoDto.getOnDutyLongitude());
            appAttendanceModel.setOnDutyLatitude(attendanceInfoDto.getOnDutyLatitude());
            appAttendanceModel.setOnDutyTime(LocalDateTime.now());
            if (attendanceRecordInfoMapper.updateOnDutyInfoByUserId(appAttendanceModel) <= 0) {
                result.setSuccess(false);
                result.setCode(ResultCode.chock_in_failed.code);
                result.setMessage(ResultCode.chock_in_failed.message);
                return result;
            }
        }
        if (attendanceInfoDto.getOffDutyStatus() != null && attendanceInfoDto.getOffDutyStatus() > 0) {
            appAttendanceModel.setOffDutyStatus(getDutyStatus(attendanceInfoDto.getOffDutyStatus(), attendanceRecordInfoMapper.selectByPrimaryKey(attendanceInfoDto.getShiftInfoId()).getTeamId(), DateUtil.formatStringToLocalDate(attendanceInfoDto.getTeamDateStr(), DatetimePattern.CHINA_FORMAT_DATETIME1), Constants.DutyType.OFF_DUTY.code));
            appAttendanceModel.setOffDutyLongitude(attendanceInfoDto.getOffDutyLongitude());
            appAttendanceModel.setOffDutyLatitude(attendanceInfoDto.getOffDutyLatitude());
            appAttendanceModel.setOffDutyTime(LocalDateTime.now());

            if (attendanceRecordInfoMapper.updateOffDutyInfoByUserId(appAttendanceModel) <= 0) {
                result.setSuccess(false);
                result.setCode(ResultCode.chock_in_failed.code);
                result.setMessage(ResultCode.chock_in_failed.message);
                return result;
            }


            //查询原始打卡记录
            AttendanceRecordInfo attendanceRecordInfo = attendanceRecordInfoMapper.selectByPrimaryKey(appAttendanceModel);
            //打下班卡同时设置考勤状态
            if (attendanceRecordInfo.getOnDutyStatus() != null && attendanceRecordInfo.getOffDutyStatus() != null &&
                    attendanceRecordInfo.getOffDutyStatus().equals(Constants.AttendanceStatus.NORMAL.code) &&
                    attendanceRecordInfo.getOnDutyStatus().equals(Constants.AttendanceStatus.NORMAL.code)) {
                attendanceRecordInfo.setStatus(Constants.AttendanceStatus.NORMAL.code);
            } else {
                attendanceRecordInfo.setStatus(Constants.AttendanceStatus.ERROR.code);
            }
            if (attendanceRecordInfoMapper.updateByPrimaryKeySelective(attendanceRecordInfo) <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.update_status_failed.code);
                result.setMessage(ResultCode.update_status_failed.message);
                return result;
            }

        }

        return result;
    }

    @Override
    public ComResult queryShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AppShiftModel appShiftModel = new AppShiftModel();
        appShiftModel.setUserId(JwtTokenUtil.getGlobalUserId());
        appShiftModel.setStartDate(attendanceInfoDto.getStartDate());
        appShiftModel.setEndDate(attendanceInfoDto.getEndDate());
        appShiftModel.setTeamConfirmStatus(attendanceInfoDto.getTeamConfirmStatus());
        appShiftModel.setTeamBatchNo(attendanceInfoDto.getShiftBatchNo());
        appShiftModel.setPage(attendanceInfoDto.getCurrent());
        appShiftModel.setPageSize(attendanceInfoDto.getPageSize());
        result.setData(attendanceRecordInfoMapper.selectAppShiftInfoByCondition(appShiftModel));
        return result;
    }

    @Override
    public ComResult queryAttendanceInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AppShiftModel appShiftModel = new AppShiftModel();
        appShiftModel.setUserId(JwtTokenUtil.getGlobalUserId());
        appShiftModel.setStartDate(attendanceInfoDto.getStartDate());
        appShiftModel.setEndDate(attendanceInfoDto.getEndDate());
        appShiftModel.setAttendanceConfirmStatus(attendanceInfoDto.getAttendanceConfirmStatus());
        appShiftModel.setAttendanceBatchNo(attendanceInfoDto.getAttendanceBatchNo());
        appShiftModel.setPage(attendanceInfoDto.getCurrent());
        appShiftModel.setPageSize(attendanceInfoDto.getPageSize());
        AppAttendanceModel appAttendanceModel = attendanceRecordInfoMapper.selectAppAttendanceTotalByCondition(appShiftModel);
        appAttendanceModel.setAttendanceList(attendanceRecordInfoMapper.selectAppShiftInfoByCondition(appShiftModel).getList());
        result.setData(appAttendanceModel);
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult confirmShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("更新成功!").build();
        if (attendanceRecordInfoMapper.updateShiftConfirmStatusById(attendanceInfoDto.getShiftList(), Constants.ConfirmStatus.CONFIRM.code) <= 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.confirm_shift_failed.code);
            result.setMessage(ResultCode.confirm_shift_failed.message);
            return result;
        }
        List<String> batchNoList = attendanceRecordInfoMapper.selectTeamBatchNo(attendanceInfoDto.getShiftList());
        if (batchNoList != null && batchNoList.size() > 0) {
            if (userMsgInfoMapper.updateConfirmStatus(JwtTokenUtil.getGlobalUserId(), batchNoList, Constants.MsgStatus.CONFIRM.code) <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.confirm_shift_msg_failed.code);
                result.setMessage(ResultCode.confirm_shift_msg_failed.message);
            }
        } else {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.confirm_no_data_failed.code);
            result.setMessage(ResultCode.confirm_no_data_failed.message);
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult confirmAttendanceInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("更新成功!").build();
        if (attendanceRecordInfoMapper.updateAttendanceConfirmStatusById(attendanceInfoDto.getAttendanceList(), Constants.ConfirmStatus.CONFIRM.code) <= 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.confirm_shift_failed.code);
            result.setMessage(ResultCode.confirm_shift_failed.message);
            return result;
        }
        List<String> batchNoList = attendanceRecordInfoMapper.selectAttendanceBatchNo(attendanceInfoDto.getAttendanceList());
        if (batchNoList != null && batchNoList.size() > 0) {
            if (userMsgInfoMapper.updateConfirmStatus(JwtTokenUtil.getGlobalUserId(), batchNoList, Constants.MsgStatus.CONFIRM.code) <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.confirm_shift_msg_failed.code);
                result.setMessage(ResultCode.confirm_shift_msg_failed.message);
            }
        } else {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.confirm_no_data_failed.code);
            result.setMessage(ResultCode.confirm_no_data_failed.message);
        }

        return result;
    }

    @Override
    public ComResult queryAnnualLeave(AnnualLeaveInfoDto annualLeaveInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AnnualLeaveInfo annualLeaveInfo = new AnnualLeaveInfo();
        annualLeaveInfo.setUserId(JwtTokenUtil.getGlobalUserId());
        annualLeaveInfo.setYear(annualLeaveInfoDto.getYear());
        result.setData(annualLeaveInfoMapper.selectByUserIdAndYear(annualLeaveInfo, JwtTokenUtil.getGlobalGroupId()));
        return result;
    }

    @Override
    public ComResult queryUserInfoByGroupId(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel userModel = new UserModel();
        userModel.setGroupId(groupInfoDto.getId());
        userModel.setPage(groupInfoDto.getCurrent());
        userModel.setPageSize(groupInfoDto.getPageSize());
        result.setData(userInfoMapper.selectByCondition(userModel));
        return result;
    }

    @Override
    public ComResult querySubGroupByGroupId(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(groupInfoMapper.selectGroupInfoByUpperGroupId(groupInfoDto.getId()));
        return result;
    }

    @Override
    public ComResult queryMsg(MsgDto msgDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserMsgInfo userMsgInfo = new UserMsgInfo();
        userMsgInfo.setUserId(JwtTokenUtil.getGlobalUserId());
        userMsgInfo.setPage(msgDto.getCurrent());
        userMsgInfo.setPageSize(msgDto.getPageSize());
        result.setData(userMsgInfoMapper.selectByCondition(userMsgInfo));
        return result;
    }

    @Override
    public ComResult queryUnConfirmInfo(MsgDto msgDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel userModel = new UserModel();
        AppShiftModel appShiftModel = new AppShiftModel();
        appShiftModel.setPage(-1);
        appShiftModel.setUserId(JwtTokenUtil.getGlobalUserId());
        if (Constants.MsgType.TEAM.code.equals(msgDto.getMsgType())) {
            appShiftModel.setTeamBatchNo(userMsgInfoMapper.selectUnConfirmBatchNoByType(msgDto.getMsgType(), JwtTokenUtil.getGlobalUserId()));
            if (appShiftModel.getTeamBatchNo() != null && !appShiftModel.getTeamBatchNo().isEmpty()) {
                userModel.setUnConfirmTeamList(attendanceRecordInfoMapper.selectTotalAppShiftInfoByCondition(appShiftModel));
            } else {
                result.setSuccess(false);
                result.setCode(ResultCode.confirm_no_data_failed.code);
                result.setMessage(ResultCode.confirm_no_data_failed.message);
                return result;
            }
        } else if (Constants.MsgType.ATTENDANCE.code.equals(msgDto.getMsgType())) {
            appShiftModel.setAttendanceBatchNo(userMsgInfoMapper.selectUnConfirmBatchNoByType(msgDto.getMsgType(), JwtTokenUtil.getGlobalUserId()));
            if (appShiftModel.getAttendanceBatchNo() != null && !appShiftModel.getAttendanceBatchNo().isEmpty()) {
                AppAttendanceModel appAttendanceModel = attendanceRecordInfoMapper.selectAppAttendanceTotalByCondition(appShiftModel);
                userModel.setTotalDays(appAttendanceModel.getTotalDays());
                userModel.setTotalHours(appAttendanceModel.getTotalHours());
                userModel.setTotalError(appAttendanceModel.getTotalError());
                userModel.setUnConfirmAttendanceList(attendanceRecordInfoMapper.selectAppShiftInfoByCondition(appShiftModel).getList());
            } else {
                result.setSuccess(false);
                result.setCode(ResultCode.confirm_no_data_failed.code);
                result.setMessage(ResultCode.confirm_no_data_failed.message);
                return result;
            }
        }
        result.setData(userModel);
        return result;
    }

    @Override
    public ComResult queryPersonalInfo(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserInfo userInfo = new UserInfo();
        userInfo.setId(JwtTokenUtil.getGlobalUserId());
        result.setData(userInfoMapper.selectByPrimaryKey(userInfo));
        return result;
    }

    @Override
    public ComResult realtimeLocation(RealTimeRecordInfoDto realTimeRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("上传成功!").build();

        if (realTimeRecordInfoDto.getLatitude() != null && realTimeRecordInfoDto.getLongitude() != null
                && realTimeRecordInfoDto.getLongitude().setScale(0, BigDecimal.ROUND_DOWN).longValue() > 0
                && realTimeRecordInfoDto.getLatitude().setScale(0, BigDecimal.ROUND_DOWN).longValue() > 0
                && realTimeRecordInfoDto.getSpeed().setScale(0, BigDecimal.ROUND_DOWN).longValue() >= 0) {
            RealTimeRecordInfo realTimeRecordInfo = new RealTimeRecordInfo();
            realTimeRecordInfo.setCreateDate(LocalDateTime.now());
            realTimeRecordInfo.setUserId(JwtTokenUtil.getGlobalUserId());
            realTimeRecordInfo.setLocalRecordId(realTimeRecordInfoDto.getLocalRecordId());
            realTimeRecordInfo.setLongitude(realTimeRecordInfoDto.getLongitude());
            realTimeRecordInfo.setLatitude(realTimeRecordInfoDto.getLatitude());
            realTimeRecordInfo.setDeviceNo(realTimeRecordInfoDto.getDeviceNo());
            realTimeRecordInfo.setDistance(realTimeRecordInfoDto.getDistance());
            realTimeRecordInfo.setSpeed(realTimeRecordInfoDto.getSpeed());
            if (realTimeRecordInfoMapper.insert(realTimeRecordInfo) != 1) {
                result.setSuccess(false);
                result.setCode(ResultCode.realtime_location_failed.code);
                result.setMessage(ResultCode.realtime_location_failed.message);
            }
        } else {
            result.setCode(ResultCode.realtime_location_cancel.code);
            result.setMessage(ResultCode.realtime_location_cancel.message);
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult randomChockIn(RandomRecordInfoDto randomRecordInfoDto) throws IOException {
        ComResult<Object> result = ComResult.builder().success(true).message("打卡成功!").build();
        RandomRecordInfo randomRecordInfo = randomRecordInfoMapper.selectByPrimaryKey(randomRecordInfoDto.getId());

        //验证是否本人
        ComResult<FaceMatchDto> faceMatchDtoComResult = baiduFaceCompose.faceMathch(Base64.decodeBase64(randomRecordInfoDto.getImage()),
                getUserFaceImage(JwtTokenUtil.getGlobalUserId()));
        if (!faceMatchDtoComResult.isSuccess() || faceMatchDtoComResult.getData().getScore() < baiduFaceCompose.getScale()) {
            result.setSuccess(false);
            result.setCode(ResultCode.check_failed.code);
            result.setMessage(ResultCode.check_failed.message);
            return result;
        }

        if (randomRecordInfo != null) {
            randomRecordInfo.setLatitude(randomRecordInfoDto.getLatitude());
            randomRecordInfo.setLongitude(randomRecordInfoDto.getLongitude());
            randomRecordInfo.setDistance(randomRecordInfoDto.getDistance());
            randomRecordInfo.setCheckTime(LocalDateTime.now());
            randomRecordInfo.setStatus(getRandomStatus(randomRecordInfo.getRecordTime(), randomRecordInfo.getMinuteStep(), randomRecordInfoDto.getDistance()));
            if (randomRecordInfoMapper.updateRandomStatus(randomRecordInfo) != 1) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.chock_in_failed.code);
                result.setMessage(ResultCode.chock_in_failed.message);
                return result;
            }

            if (userMsgInfoMapper.updateRandomStatus(JwtTokenUtil.getGlobalUserId(), randomRecordInfoDto.getLocalRecordId().toString(), Constants.MsgStatus.CONFIRM.code) <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.random_msg_update_failed.code);
                result.setMessage(ResultCode.random_msg_update_failed.message);
                return result;
            }
        } else {
            result.setSuccess(false);
            result.setCode(ResultCode.chock_in_failed.code);
            result.setMessage(ResultCode.chock_in_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryLeaveType() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(leaveTypeInfoMapper.selectAll());
        return result;
    }

    @Override
    public ComResult queryRandomInfo(RandomRecordInfoDto randomRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        RandomRecordInfo randomRecordInfo = new RandomRecordInfo();
        randomRecordInfo.setUserId(JwtTokenUtil.getGlobalUserId());
        randomRecordInfo.setLocalRecordId(randomRecordInfoDto.getLocalRecordId());
        result.setData(randomRecordInfoMapper.selectByCondition(randomRecordInfo));
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult addLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("创建成功!").build();
        LeaveRecordInfo leaveRecordInfo = new LeaveRecordInfo();
        leaveRecordInfo.setLeaveUserId(JwtTokenUtil.getGlobalUserId());
        leaveRecordInfo.setLeaveTypeId(leaveRecordInfoDto.getLeaveTypeId());
        leaveRecordInfo.setLeaveReason(leaveRecordInfoDto.getReason());
        if (!leaveRecordInfoDto.getStartDate().isEmpty() && !leaveRecordInfoDto.getEndDate().isEmpty()) {
            leaveRecordInfo.setStartDate(DateUtil.formatStringToLocalDateTime(leaveRecordInfoDto.getStartDate(), DatetimePattern.CHINA_FORMAT_DATETIME1));
            leaveRecordInfo.setEndDate(DateUtil.formatStringToLocalDateTime(leaveRecordInfoDto.getEndDate(), DatetimePattern.CHINA_FORMAT_DATETIME1));

            if (leaveRecordInfo.getEndDate().isBefore(leaveRecordInfo.getStartDate()) ){

                result.setSuccess(false);
                result.setCode(ResultCode.leave_datetime_failed.code);
                result.setMessage(ResultCode.leave_datetime_failed.message);
                return result;
            }

            leaveRecordInfo.setStartDate(DateUtil.formatStringToLocalDateTime(leaveRecordInfoDto.getStartDate(), DatetimePattern.CHINA_FORMAT_DATETIME1));
            leaveRecordInfo.setEndDate(DateUtil.formatStringToLocalDateTime(leaveRecordInfoDto.getEndDate(), DatetimePattern.CHINA_FORMAT_DATETIME1));
        }
        leaveRecordInfo.setHours(new BigDecimal(leaveRecordInfoDto.getHours()));
        leaveRecordInfo.setCreateDate(LocalDateTime.now());
        leaveRecordInfo.setFirstApprovalId(groupInfoMapper.selectFirstApprovalUserIdByGroupId(JwtTokenUtil.getGlobalGroupId()));
        leaveRecordInfo.setFirstApprovalStatus(Constants.ApprovalStatus.UN_APPROVAL.code);
        leaveRecordInfo.setSecondApprovalId(groupInfoMapper.selectSecondApprovalUserIdByGroupId(JwtTokenUtil.getGlobalGroupId()));
        leaveRecordInfo.setSecondApprovalStatus(Constants.ApprovalStatus.UN_APPROVAL.code);
        if (leaveRecordInfoMapper.insertSelective(leaveRecordInfo) != 1) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.leave_failed.code);
            result.setMessage(ResultCode.leave_failed.message);
            return result;
        }

        //创建通知人清单
        List<UserMsgInfo> userMsgList = new ArrayList<>();
        if (leaveRecordInfoDto.getNoticeList() != null && leaveRecordInfoDto.getNoticeList().size() > 0) {

            for (UserMsgInfo userMsgInfo : leaveRecordInfoDto.getNoticeList()) {
                userMsgInfo.setMsgType(Constants.MsgType.LEAVE.code);
                userMsgInfo.setTitle(Constants.MsgType.LEAVE.title);
                userMsgInfo.setText(Constants.MsgType.LEAVE.text);
                userMsgInfo.setRelated(leaveRecordInfo.getId().toString());
                userMsgInfo.setCreateDate(LocalDateTime.now());
                userMsgInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                userMsgInfo.setStatus(Constants.MsgStatus.UNSEND.code);

                userMsgList.add(userMsgInfo);
            }
        }

        //默认添加各大队内勤为通知人
        /*
        GroupInfo groupInfo = groupInfoMapper.selectUpperGroupInfoByGroupId(JwtTokenUtil.getGlobalGroupId());
        if (groupInfo != null && groupInfo.getId() > 0){
            for (UserMsgInfo user : userMsgInfoMapper.selectDefaultUserToNotice(groupInfo.getId(), "内勤")) {
                user.setMsgType(Constants.MsgType.LEAVE.code);
                user.setTitle(Constants.MsgType.LEAVE.title);
                user.setText(Constants.MsgType.LEAVE.text);
                user.setRelated(leaveRecordInfo.getId().toString());
                user.setCreateDate(LocalDateTime.now());
                user.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                user.setStatus(Constants.MsgStatus.UNSEND.code);
                userMsgList.add(user);
            }
        }*/

        //一级审批人
        if (leaveRecordInfo.getFirstApprovalId() != null) {
            UserMsgInfo firstUser = new UserMsgInfo();
            firstUser.setUserId(leaveRecordInfo.getFirstApprovalId());
            firstUser.setMsgType(Constants.MsgType.APPROVAL.code);
            firstUser.setTitle(Constants.MsgType.APPROVAL.title);
            firstUser.setText(Constants.MsgType.APPROVAL.text);
            firstUser.setRelated(leaveRecordInfo.getId().toString());
            firstUser.setCreateDate(LocalDateTime.now());
            firstUser.setCreateUserId(JwtTokenUtil.getGlobalUserId());
            firstUser.setStatus(Constants.MsgStatus.UNSEND.code);
            userMsgList.add(firstUser);
        }

        //二级审批人
        if (leaveRecordInfo.getSecondApprovalId() != null) {
            UserMsgInfo secondUser = new UserMsgInfo();
            secondUser.setUserId(leaveRecordInfo.getSecondApprovalId());
            secondUser.setMsgType(Constants.MsgType.APPROVAL.code);
            secondUser.setTitle(Constants.MsgType.APPROVAL.title);
            secondUser.setText(Constants.MsgType.APPROVAL.text);
            secondUser.setRelated(leaveRecordInfo.getId().toString());
            secondUser.setCreateDate(LocalDateTime.now());
            secondUser.setCreateUserId(JwtTokenUtil.getGlobalUserId());
            secondUser.setStatus(Constants.MsgStatus.UNSEND.code);
            userMsgList.add(secondUser);
        }


        if (userMsgList.size() > 0) {
            if (userMsgInfoMapper.insertBatch(userMsgList) < 1) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.notice_failed.code);
                result.setMessage(ResultCode.notice_failed.message);
                return result;
            }
        } else {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.approval_check_failed.code);
            result.setMessage(ResultCode.approval_check_failed.message);
            return result;
        }

        return result;
    }

    @Override
    public ComResult cancelLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("撤销成功!").build();
        LeaveRecordInfo leaveRecordInfo = new LeaveRecordInfo();
        leaveRecordInfo.setId(leaveRecordInfoDto.getId());
        leaveRecordInfo.setFirstApprovalStatus(Constants.ApprovalStatus.CANCEL.code);
        leaveRecordInfo.setSecondApprovalStatus(Constants.ApprovalStatus.CANCEL.code);
        if (leaveRecordInfoMapper.updateByPrimaryKeySelective(leaveRecordInfo) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.cancel_failed.code);
            result.setMessage(ResultCode.cancel_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryUserInfo(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel userModel = new UserModel();
        userModel.setUserName(userDto.getUserName());
        userModel.setGroupId(userDto.getGroupId());
        userModel.setHrLevel(userDto.getHrLevel());
        userModel.setPage(userDto.getCurrent());
        userModel.setPageSize(userDto.getPageSize());
        result.setData(userInfoMapper.selectByCondition(userModel));
        return result;
    }

    @Override
    public ComResult queryReplaceUserList(ChangeRecordInfoDto changeRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        ChangeRecordModel changeRecordModel = new ChangeRecordModel();
        changeRecordModel.setAttendanceId(changeRecordInfoDto.getAttendanceId());
        changeRecordModel.setPage(changeRecordInfoDto.getCurrent());
        changeRecordModel.setPageSize(changeRecordInfoDto.getPageSize());
        //取当前班的时间范围
        //ParamMap timeStamp = attendanceRecordInfoMapper.selectCurrentShiftTimestamp(changeRecordInfoDto.getAttendanceId());
        ParamMap timeStamp = new ParamMap();
        timeStamp.put("page", changeRecordInfoDto.getCurrent());
        timeStamp.put("pageSize", changeRecordInfoDto.getPageSize());
        timeStamp.put("currentUserId", JwtTokenUtil.getGlobalUserId());
        timeStamp.put("currentGroupId", JwtTokenUtil.getGlobalGroupId());

        //查当前时间可用人员
        result.setData(userInfoMapper.selectChangeUserListByTime(timeStamp));
        return result;
    }

    @Override
    public ComResult queryLeaveHistory(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        LeaveRecordModel leaveRecordModel = new LeaveRecordModel();
        leaveRecordModel.setLeaveUserId(JwtTokenUtil.getGlobalUserId());
        leaveRecordModel.setLeaveTypeId(leaveRecordInfoDto.getLeaveTypeId());
        leaveRecordModel.setIsEffective(leaveRecordInfoDto.getIsEffective());
        leaveRecordModel.setPage(leaveRecordInfoDto.getCurrent());
        leaveRecordModel.setPageSize(leaveRecordInfoDto.getPageSize());
        IPageInfo<LeaveRecordModel> list = leaveRecordInfoMapper.selectByCondition(leaveRecordModel);
        for (LeaveRecordModel model : list.getList()) {
            model.setNoticeList(userMsgInfoMapper.selectByLeaveRecordId(model.getId()));

            //根据请假单ID查询班表信息
            model.setShiftList(attendanceRecordInfoMapper.selectByLeaveRecordId(model.getId()));
        }
        result.setData(list);
        return result;
    }

    @Override
    public ComResult queryLeaveApprovalInfo(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        LeaveRecordModel leaveRecordModel = new LeaveRecordModel();
        leaveRecordModel.setPage(leaveRecordInfoDto.getCurrent());
        leaveRecordModel.setPageSize(leaveRecordInfoDto.getPageSize());
        leaveRecordModel.setApprovalType(leaveRecordInfoDto.getApprovalType());
        leaveRecordModel.setFirstApprovalId(JwtTokenUtil.getGlobalUserId());
        leaveRecordModel.setSecondApprovalId(JwtTokenUtil.getGlobalUserId());
        IPageInfo<LeaveRecordModel> list = leaveRecordInfoMapper.selectApprovalInfoByCondition(leaveRecordModel);
        for (LeaveRecordModel model : list.getList()) {

            model.setNoticeList(userMsgInfoMapper.selectByLeaveRecordId(model.getId()));

            //未通过一级审批，需查询排班信息
            if (model.getFirstApprovalStatus() == 1) {
                AppShiftModel appShiftModel = new AppShiftModel();
                appShiftModel.setUserId(model.getLeaveUserId());
                appShiftModel.setStartDate(DateUtil.formatDateTimeToString(DatetimePattern.CHINA_FORMAT_DATETIME1, model.getStartDate()));
                appShiftModel.setEndDate(DateUtil.formatDateTimeToString(DatetimePattern.CHINA_FORMAT_DATETIME1, model.getEndDate()));
                model.setShiftList(attendanceRecordInfoMapper.selectNeedChangeShiftList(appShiftModel).getList());
            } else {
                //通过一级审批，直接根据调班查询
                model.setShiftList(attendanceRecordInfoMapper.selectByLeaveRecordId(model.getId()));
            }

        }
        result.setData(list);
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult approvalLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("审批成功!").build();
        LeaveRecordInfo leaveRecordInfo = leaveRecordInfoMapper.selectByPrimaryKey(leaveRecordInfoDto.getId());
        //一级审批
        if (leaveRecordInfoDto.getFirstApprovalStatus() != null && JwtTokenUtil.getGlobalUserId().equals(leaveRecordInfo.getFirstApprovalId())) {
            boolean isSameApproval = false;

            leaveRecordInfo.setFirstApprovalDate(LocalDateTime.now());
            leaveRecordInfo.setFirstApprovalStatus(leaveRecordInfoDto.getFirstApprovalStatus());
            leaveRecordInfo.setFirstApprovalRemark(leaveRecordInfoDto.getFirstApprovalRemark());


            //一级审批与二级审批为同一个人，并且均为“同意”，则同步进行二级审批操作
            if (leaveRecordInfo.getFirstApprovalId().equals(leaveRecordInfo.getSecondApprovalId()) && Constants.ApprovalStatus.AGREE.code.equals(leaveRecordInfo.getFirstApprovalStatus())) {
                isSameApproval = true;

                leaveRecordInfo.setSecondApprovalDate(LocalDateTime.now());
                leaveRecordInfo.setSecondApprovalStatus(leaveRecordInfoDto.getFirstApprovalStatus());
                leaveRecordInfo.setSecondApprovalRemark(leaveRecordInfoDto.getFirstApprovalRemark());


                //年假扣除
                if (Constants.LeaveType.ANNUAL.code.equals(leaveRecordInfoDto.getApprovalType())) {
                    //年假扣除情况等
                    AnnualLeaveInfo annualLeaveInfo = new AnnualLeaveInfo();
                    annualLeaveInfo.setUserId(leaveRecordInfo.getLeaveUserId());
                    annualLeaveInfo.setUsedCount(leaveRecordInfo.getHours());
                    if (annualLeaveInfoMapper.updateAnnualUsedCount(annualLeaveInfo) != 1) {
                        //回滚事务
                        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                        result.setSuccess(false);
                        result.setCode(ResultCode.update_annual_failed.code);
                        result.setMessage(ResultCode.update_annual_failed.message);
                        return result;
                    }
                }
            }


            //创建调班单
            if (leaveRecordInfoDto.getShiftList().size() > 0) {
                for (ChangeRecordInfo change : leaveRecordInfoDto.getShiftList()) {
                    change.setLeaveRecordId(leaveRecordInfoDto.getId());
                    change.setCreateDate(LocalDateTime.now());
                    change.setStatus(isSameApproval ? Constants.ChangeRecordStatus.TAKE_EFFECT.code : Constants.ChangeRecordStatus.UN_TAKE_EFFECT.code);
                    if (changeRecordInfoMapper.insertSelective(change) == 1) {

                        if (isSameApproval) {

                            //同步二级审批时，需新增排班记录
                            AttendanceRecordInfo attendanceRecordInfo = attendanceRecordInfoMapper.selectByPrimaryKey(change.getAttendanceId());
                            attendanceRecordInfo.setId(null);
                            attendanceRecordInfo.setUserId(change.getReplaceUserId());
                            attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                            attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                            attendanceRecordInfo.setHours(change.getHours());
                            attendanceRecordInfo.setRecordType(Constants.ShiftType.CHANGE.code);
                            attendanceRecordInfo.setTeamBatchNo(getBatchNo("T"));
                            if (attendanceRecordInfoMapper.insertSelective(attendanceRecordInfo) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.new_shift_add_failed.code);
                                result.setMessage(ResultCode.new_shift_add_failed.message);
                                return result;
                            }

                            //创建新排班人员通知
                            UserMsgInfo userMsgInfo = new UserMsgInfo();
                            userMsgInfo.setUserId(change.getReplaceUserId());
                            userMsgInfo.setMsgType(Constants.MsgType.TEAM.code);
                            userMsgInfo.setTitle(Constants.MsgType.TEAM.title);
                            userMsgInfo.setText(Constants.MsgType.TEAM.text);
                            userMsgInfo.setRelated(attendanceRecordInfo.getTeamBatchNo());
                            userMsgInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                            userMsgInfo.setCreateDate(LocalDateTime.now());
                            userMsgInfo.setStatus(Constants.MsgStatus.UNSEND.code);
                            if (userMsgInfoMapper.insertSelective(userMsgInfo) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.notice_failed.code);
                                result.setMessage(ResultCode.notice_failed.message);
                                return result;
                            }

                            //修改原排班记录状态
                            if (changeRecordInfoMapper.updateOldAttendanceById(change.getAttendanceId()) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.change_failed.code);
                                result.setMessage(ResultCode.change_failed.message);
                                return result;
                            }
                        }

                    } else {

                        //回滚事务
                        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                        result.setSuccess(false);
                        result.setCode(ResultCode.change_failed.code);
                        result.setMessage(ResultCode.change_failed.message);
                        return result;
                    }
                }
            }

            //创建通知清单
            if (leaveRecordInfoDto.getNoticeList().size() > 0) {

                //查询已有的通知名单
                Set<Long> userList = userMsgInfoMapper.selectNoticeUserListByLeaveId(leaveRecordInfoDto.getId().toString(), Constants.MsgType.LEAVE.code);

                for (UserMsgInfo userMsgInfo : leaveRecordInfoDto.getNoticeList()) {

                    //已包含通知用户不需要重复添加
                    if (userList.contains(userMsgInfo.getUserId())) {
                        continue;
                    }

                    userMsgInfo.setMsgType(Constants.MsgType.LEAVE.code);
                    userMsgInfo.setTitle(Constants.MsgType.LEAVE.title);
                    userMsgInfo.setText(Constants.MsgType.LEAVE.text);
                    userMsgInfo.setRelated(leaveRecordInfoDto.getId().toString());
                    userMsgInfo.setCreateDate(LocalDateTime.now());
                    userMsgInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                    userMsgInfo.setStatus(isSameApproval ? Constants.MsgStatus.UNSEND.code : Constants.MsgStatus.UNCONFIRM.code);

                    if (userMsgInfoMapper.insertSelective(userMsgInfo) != 1) {
                        //回滚事务
                        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                        result.setSuccess(false);
                        result.setCode(ResultCode.notice_failed.code);
                        result.setMessage(ResultCode.notice_failed.message);
                        return result;
                    }
                }
            }

        }
        //二级审批
        else if (leaveRecordInfoDto.getSecondApprovalStatus() != null && JwtTokenUtil.getGlobalUserId().equals(leaveRecordInfo.getSecondApprovalId())) {
            leaveRecordInfo.setSecondApprovalDate(LocalDateTime.now());
            leaveRecordInfo.setSecondApprovalStatus(leaveRecordInfoDto.getSecondApprovalStatus());
            leaveRecordInfo.setSecondApprovalRemark(leaveRecordInfoDto.getSecondApprovalRemark());

            //审批同意
            if (Constants.ApprovalStatus.AGREE.code.equals(leaveRecordInfo.getSecondApprovalStatus())) {

                //年假扣除
                if (Constants.LeaveType.ANNUAL.code.equals(leaveRecordInfoDto.getApprovalType())) {
                    //TODO：年假扣除情况等
                    AnnualLeaveInfo annualLeaveInfo = new AnnualLeaveInfo();
                    annualLeaveInfo.setUserId(leaveRecordInfo.getLeaveUserId());
                    annualLeaveInfo.setUsedCount(leaveRecordInfo.getHours());
                    if (annualLeaveInfoMapper.updateAnnualUsedCount(annualLeaveInfo) != 1) {
                        //回滚事务
                        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                        result.setSuccess(false);
                        result.setCode(ResultCode.update_annual_failed.code);
                        result.setMessage(ResultCode.update_annual_failed.message);
                        return result;
                    }
                }

                //更新调班单
                if (leaveRecordInfoDto.getShiftList() != null && leaveRecordInfoDto.getShiftList().size() > 0) {
                    for (ChangeRecordInfo change : leaveRecordInfoDto.getShiftList()) {
                        change.setLeaveRecordId(leaveRecordInfoDto.getId());
                        change.setStatus(Constants.ChangeRecordStatus.TAKE_EFFECT.code);
                        if (changeRecordInfoMapper.updateStatusByLeaveId(change) < 1) {
                            //回滚事务
                            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                            result.setSuccess(false);
                            result.setCode(ResultCode.change_failed.code);
                            result.setMessage(ResultCode.change_failed.message);
                            return result;
                        } else {
                            AttendanceRecordInfo attendanceRecordInfo = attendanceRecordInfoMapper.selectByPrimaryKey(change.getAttendanceId());
                            attendanceRecordInfo.setId(null);
                            attendanceRecordInfo.setUserId(change.getReplaceUserId());
                            attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                            attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                            attendanceRecordInfo.setHours(change.getHours());
                            attendanceRecordInfo.setRecordType(Constants.ShiftType.CHANGE.code);
                            attendanceRecordInfo.setTeamBatchNo(getBatchNo("T"));
                            if (attendanceRecordInfoMapper.insertSelective(attendanceRecordInfo) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.new_shift_add_failed.code);
                                result.setMessage(ResultCode.new_shift_add_failed.message);
                                return result;
                            }
                            UserMsgInfo userMsgInfo = new UserMsgInfo();
                            userMsgInfo.setUserId(change.getReplaceUserId());
                            userMsgInfo.setMsgType(Constants.MsgType.TEAM.code);
                            userMsgInfo.setTitle(Constants.MsgType.TEAM.title);
                            userMsgInfo.setText(Constants.MsgType.TEAM.text);
                            userMsgInfo.setRelated(attendanceRecordInfo.getTeamBatchNo());
                            userMsgInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                            userMsgInfo.setCreateDate(LocalDateTime.now());
                            userMsgInfo.setStatus(Constants.MsgStatus.UNSEND.code);
                            if (userMsgInfoMapper.insertSelective(userMsgInfo) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.notice_failed.code);
                                result.setMessage(ResultCode.notice_failed.message);
                                return result;
                            }

                            //修改原排班记录状态
                            if (changeRecordInfoMapper.updateOldAttendanceById(change.getAttendanceId()) != 1) {
                                //回滚事务
                                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                                result.setSuccess(false);
                                result.setCode(ResultCode.change_failed.code);
                                result.setMessage(ResultCode.change_failed.message);
                                return result;
                            }
                        }
                    }
                }
                //更新通知清单
                if (leaveRecordInfoDto.getNoticeList() != null && leaveRecordInfoDto.getNoticeList().size() > 0) {
                    for (UserMsgInfo userMsgInfo : userMsgInfoMapper.selectByLeaveRecordId(leaveRecordInfoDto.getId())) {
                        userMsgInfo.setStatus(Constants.MsgStatus.UNSEND.code);
                        if (userMsgInfoMapper.updateByPrimaryKeySelective(userMsgInfo) != 1) {
                            //回滚事务
                            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                            result.setSuccess(false);
                            result.setCode(ResultCode.notice_failed.code);
                            result.setMessage(ResultCode.notice_failed.message);
                            return result;
                        }
                    }
                }

            }

        } else {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.approval_check_failed.code);
            result.setMessage(ResultCode.approval_check_failed.message);
            return result;
        }

        if (leaveRecordInfoMapper.updateByPrimaryKeySelective(leaveRecordInfo) != 1) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.approval_failed.code);
            result.setMessage(ResultCode.approval_failed.message);
            return result;
        }

        return result;
    }

    @Override
    public ComResult uploadFaceImageFirst(UserDto userDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("上传成功!");

        final byte[] docBytes = Base64.decodeBase64(userDto.getImage());
        // 获取当前用户信息
        List<UserModel> userModels = userInfoMapper.queryLoginInfoByUserId(JwtTokenUtil.getGlobalUserId());
        if (null == userModels || userModels.isEmpty()) {
            resultBuilder.success(false).code(ResultCode.not_login.code).message(ResultCode.not_login.message);
        } else {
            UserModel userModel = userModels.get(0);
            // Oss路径分隔符必须写死/
            String remoteFilePath = "FaceBasic/" + userModel.getIdCard()
                    + DateUtil.getCurrentDateTime(DatetimePattern.CHINA_FORMAT_DATETIME5)
                    + "-ffi" + ".png";
            boolean uploadResult = ossUtil.uploadFileInputStream(aliyunOssConfig.getFaceBucket(),
                    remoteFilePath, new ByteArrayInputStream(docBytes), true);
            if (uploadResult) {
                AppLoginInfo appLoginInfo = appLoginInfoMapper.selectByLoginNo(userModel.getLoginNo());
                appLoginInfo.setImageUrl(remoteFilePath);
                appLoginInfoMapper.updateByPrimaryKeySelective(appLoginInfo);
            } else {
                resultBuilder.success(false).code(ResultCode.first_upload_failed.code).message(ResultCode.first_upload_failed.message);
            }
        }
        return resultBuilder.build();
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult addShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        List<Long> userList = attendanceInfoDto.getUserIdList();
        if (userList.size() > 0) {
            for (Long userId : userList) {
                AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                attendanceRecordInfo.setUserId(userId);
                attendanceRecordInfo.setTeamId(attendanceInfoDto.getTeamId());
                attendanceRecordInfo.setRecordType(Constants.ShiftType.NORMAL.code);
                attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                attendanceRecordInfo.setHours(teamInfoMapper.selectByPrimaryKey(attendanceInfoDto.getTeamId()).getHours());
                attendanceRecordInfo.setTeamDate(StringUtils.parseStrToLocalDate(attendanceInfoDto.getTeamDateStr(), "yyyy-MM-dd"));
                attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                if (attendanceRecordInfoMapper.insertSelective(attendanceRecordInfo) <= 0) {
                    //回滚事务
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    result.setSuccess(false);
                    result.setCode(ResultCode.sch_team_failed.code);
                    result.setMessage(ResultCode.sch_team_failed.message);
                }
            }
        }

        return result;
    }

    @Override
    public ComResult deleteShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();
        if (attendanceRecordInfoMapper.deleteShiftById(attendanceInfoDto.getId()) != 1) {
            result.setSuccess(false);
            result.setCode(ResultCode.delete_attendance_failed.code);
            result.setMessage(ResultCode.delete_attendance_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryCustomerList() {
        return selectionService.queryCustomer(new CustomerDto());
    }

    @Override
    public ComResult queryStationList(StationDto stationDto) {
        return selectionService.queryStation(stationDto);
    }

    @Override
    public ComResult queryTeamInfo(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        TeamInfoModel model = new TeamInfoModel();
        model.setPage(teamDto.getCurrent());
        model.setPageSize(teamDto.getPageSize());
        model.setStationId(teamDto.getStationId());
        model.setCustomerId(teamDto.getCustomerId());
        result.setData(teamInfoMapper.selectByCondition(model));
        return result;
    }

    @Override
    public ComResult queryCurrentTeamShift(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AppShiftModel appShiftModel = new AppShiftModel();
        appShiftModel.setTeamId(attendanceInfoDto.getTeamId());
        appShiftModel.setTeamDate(StringUtils.parseStrToLocalDate(attendanceInfoDto.getTeamDateStr(), "yyyy-MM-dd"));
        result.setData(attendanceRecordInfoMapper.queryByTeamIdAndDate(appShiftModel));
        return result;
    }

    @Override
    public ComResult queryFreeUserList(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
        attendanceRecordModel.setGroupId(JwtTokenUtil.getGlobalGroupId());
        attendanceRecordModel.setPage(attendanceInfoDto.getCurrent());
        attendanceRecordModel.setPageSize(attendanceInfoDto.getPageSize());
        attendanceRecordModel.setTeamId(attendanceInfoDto.getTeamId());
        attendanceRecordModel.setTeamDateStr(attendanceInfoDto.getTeamDateStr());

        result.setData(userInfoMapper.selectFreeUserByTeamIdAndDate(attendanceRecordModel));
        return result;
    }

    @Override
    public ComResult queryUnSendShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
        attendanceRecordModel.setPage(attendanceInfoDto.getCurrent());
        attendanceRecordModel.setPageSize(attendanceInfoDto.getPageSize());
        attendanceRecordModel.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
        result.setData(attendanceRecordInfoMapper.selectAppTeamConfirmList(attendanceRecordModel));
        return result;
    }

    @Override
    public ComResult sendShiftInfo(AttendanceRecordInfoDto attendanceInfoDto) {
        attendanceInfoDto.setIsAllSelected(0L);
        if (attendanceInfoDto.getConfirmIdList().size() > 0) {
            List<Long> userList = new ArrayList<>();
            for (Long id : attendanceInfoDto.getConfirmIdList()) {
                AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                attendanceRecordInfo.setId(id);
                userList.add(attendanceRecordInfoMapper.selectByPrimaryKey(attendanceRecordInfo).getUserId());
            }
            attendanceInfoDto.setUserIdList(userList);
        }

        return teamService.scheduleConfirm(attendanceInfoDto);
    }

    private Long getRandomStatus(LocalDateTime time, Long minuteStep, Long distance) {

        if (Constants.RandomCheckStatus.TIME_OUT.code.equals(compareTime(time, LocalDateTime.now(), minuteStep))) {
            return Constants.RandomCheckStatus.TIME_OUT.code;
        }
        if (distance > systemInfoMapper.selectAll().get(0).getEffectiveRadius()) {
            return Constants.RandomCheckStatus.DISTANCE_OUT.code;
        }
        return Constants.RandomCheckStatus.NORMAL.code;
    }

    private byte[] getUserFaceImage(Long userId) throws IOException {
        return ossUtil.downloadFileBytes(aliyunOssConfig.getFaceBucket(), appLoginInfoMapper.selectImageByUserId(userId));
//        byte[] bytes = FileUtil.readInputStreamToByte(image);
//        image.close();
//        return bytes;
    }

    private Long compareTime(LocalDateTime time1, LocalDateTime time2, Long minuteStep) {
        Duration duration = Duration.between(time1, time2);
        if (duration.toMinutes() <= minuteStep) {
            return Constants.RandomCheckStatus.NORMAL.code;
        }
        return Constants.RandomCheckStatus.TIME_OUT.code;
    }

    private Date getExpireTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MINUTE, 5);
        return calendar.getTime();
    }

    private Long getDutyStatus(Long oldStatus, Long teamId, LocalDate teamDate, Long type) {
        TeamInfo teamInfo = teamInfoMapper.selectByPrimaryKey(teamId);

        //上班，比较当前时间与班表开始时间
        if (Constants.DutyType.ON_DUTY.code.equals(type)) {
            if (Constants.CheckDutyStatus.UNCHECKED.code.equals(oldStatus)) {
                if (LocalDate.now().isBefore(teamDate) || (LocalDate.now().isEqual(teamDate) && LocalTime.now().isBefore(teamInfo.getStartTime()))) {
                    return Constants.CheckDutyStatus.NORMAL.code;
                } else {
                    return Constants.CheckDutyStatus.ERROR.code;
                }
            }
        }
        //下班，比较当前时间与班表结束时间
        else if (Constants.DutyType.OFF_DUTY.code.equals(type)) {
            if (Constants.CheckDutyStatus.UNCHECKED.code.equals(oldStatus) || Constants.CheckDutyStatus.ERROR.code.equals(oldStatus)) {
                //排班是隔天的情况
                if (LocalDate.now().isAfter(teamDate)) {
                    if (LocalTime.now().isAfter(teamInfo.getEndTime())) {
                        return Constants.CheckDutyStatus.NORMAL.code;
                    } else {
                        return Constants.CheckDutyStatus.ERROR.code;
                    }
                }
                //排班是当天
                else if (LocalDate.now().isEqual(teamDate)) {
                    if (LocalTime.now().isAfter(teamInfo.getEndTime())) {
                        return Constants.CheckDutyStatus.NORMAL.code;
                    } else {
                        return Constants.CheckDutyStatus.ERROR.code;
                    }
                } else {
                    return Constants.CheckDutyStatus.ERROR.code;
                }
            }
        }
        return oldStatus;
    }
}
