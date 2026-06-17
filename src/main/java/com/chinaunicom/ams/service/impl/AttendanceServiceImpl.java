package com.chinaunicom.ams.service.impl;

import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.poi.ValidationUtil;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.*;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.entity.*;
import com.chinaunicom.ams.mapper.*;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.AttendanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Slf4j
@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private LeaveRecordInfoMapper leaveRecordInfoMapper;
    @Autowired
    private AnnualLeaveInfoMapper annualLeaveInfoMapper;
    @Autowired
    private RandomRecordInfoMapper randomRecordInfoMapper;
    @Autowired
    private UserInfoMapper userInfoMapper;
    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;
    @Autowired
    private SystemInfoMapper systemInfoMapper;
    @Autowired
    private RealTimeRecordInfoMapper realTimeRecordInfoMapper;
    @Autowired
    private UserMsgInfoMapper userMsgInfoMapper;

    /**
     * 查询待审批的假单
     */
    @Override
    public ComResult listLeave(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        LeaveRecordModel leaveRecordModel = new LeaveRecordModel();
        leaveRecordModel.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        leaveRecordModel.setApprovalId(JwtTokenUtil.getGlobalUserId());
        leaveRecordModel.setLeaveUserGroupId(leaveRecordInfoDto.getGroupId());
        leaveRecordModel.setLeaveUserName(leaveRecordInfoDto.getUserName());
        leaveRecordModel.setLeaveUserHrNo(leaveRecordInfoDto.getHrNo());
        leaveRecordModel.setLeaveTypeId(leaveRecordInfoDto.getLeaveTypeId());
        leaveRecordModel.setPage(leaveRecordInfoDto.getCurrent());
        leaveRecordModel.setPageSize(leaveRecordInfoDto.getPageSize());
        result.setData(leaveRecordInfoMapper.selectNeedApprovalInfo(leaveRecordModel));
        return result;
    }

    /**
     * 获取假单详细信息
     *
     * @param leaveRecordInfoDto
     */
    @Override
    public ComResult queryLeave(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        LeaveRecordModel leaveRecordModel = new LeaveRecordModel();
        leaveRecordModel.setId(leaveRecordInfoDto.getId());
        result.setData(leaveRecordInfoMapper.selectLeaveInfo(leaveRecordModel));
        return result;
    }

    /**
     * 审批假单（同意/不同意）
     *
     * @param leaveRecordInfoDto
     */
    @Override
    public ComResult approveLeave(LeaveRecordInfoDto leaveRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();
        LeaveRecordInfo leaveRecordInfo = new LeaveRecordInfo();
        leaveRecordInfo = leaveRecordInfoMapper.selectByPrimaryKey(leaveRecordInfoDto.getId());
        LeaveRecordModel leaveRecordModel = new LeaveRecordModel();
        leaveRecordModel.setFirstApprovalStatus(leaveRecordInfo.getFirstApprovalStatus());
        leaveRecordModel.setSecondApprovalStatus(leaveRecordInfo.getSecondApprovalStatus());
        leaveRecordModel.setId(leaveRecordInfoDto.getId());
        leaveRecordModel.setApprovalStatus(leaveRecordInfoDto.getApprovalStatus());
        leaveRecordModel.setApprovalDate(LocalDateTime.now());
        leaveRecordModel.setApprovalRemark(leaveRecordInfoDto.getApprovalRemark());
        if (leaveRecordModel.getFirstApprovalStatus() == 1) {
            if (leaveRecordInfoMapper.updateApprovalStatusFirst(leaveRecordModel) <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                result.setSuccess(false);
                result.setCode(ResultCode.approval_failed.code);
                result.setMessage(ResultCode.approval_failed.message);
            }
        } else if (leaveRecordModel.getFirstApprovalStatus() == 2) {
            if (leaveRecordModel.getSecondApprovalStatus() == 1) {
                if (leaveRecordInfoMapper.updateApprovalStatusSecond(leaveRecordModel) <= 0) {
                    //回滚事务
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    result.setSuccess(false);
                    result.setCode(ResultCode.approval_failed.code);
                    result.setMessage(ResultCode.approval_failed.message);
                }
            }
        }
        return result;
    }


    /**
     * 总体出勤情况查询
     */
    @Override
    public ComResult attendanceList(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel user = new UserModel();
        user.setPage(userDto.getCurrent());
        user.setPageSize(userDto.getPageSize());
        user.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        user.setGroupId(userDto.getGroupId());
        user.setHrNo(userDto.getHrNo());
        user.setUserName(userDto.getUserName());
        user.setStartDate(userDto.getStartDate());
        user.setEndDate(userDto.getEndDate());
        result.setData(userInfoMapper.onDutyStatistics(user));
        return result;
    }

    /**
     * 个人出勤情况查询
     *
     * @return
     */
    @Override
    public ComResult attendanceQueryByDay(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();

        UserModel user = new UserModel();
        user.setId(userDto.getId());
        user.setStartDate(userDto.getQueryDate());
        user.setEndDate(userDto.getQueryDate());
        user.setPage(userDto.getCurrent());
        user.setPageSize(userDto.getPageSize());

        result.setData(userInfoMapper.personelOnDutyStatistics(user));
        return result;
    }

    @Override
    public ComResult attendanceQueryByTotal(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel user = new UserModel();
        user.setId(userDto.getId());
        user.setStartDate(userDto.getStartDate());
        user.setEndDate(userDto.getEndDate());

        UserModel userModel = new UserModel();
        userModel.setAttendanceDateList(userInfoMapper.getAttendanceDateList(user));
        userModel.setErrorDateList(userInfoMapper.getErrorDateList(user));
        userModel.setLeaveDateList(userInfoMapper.getLeaveDateList(user));

        user = userInfoMapper.getAttendanceStatistics(user);
        if (user != null) {
            userModel.setHours(user.getHours());
            userModel.setRealHours(user.getRealHours());
            userModel.setOverTimeHours(user.getOverTimeHours());
            userModel.setSickLeaveHours(user.getSickLeaveHours());
            userModel.setCasualLeaveHours(user.getCasualLeaveHours());
        }

        result.setData(userModel);
        return result;
    }

    /**
     * 考勤班次对应点位轨迹
     *
     * @param attendanceRecordInfoDto
     * @return
     */
    @Override
    public ComResult attendanceRealTimeQuery(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel model = new AttendanceRecordModel();
        model.setPageSize(attendanceRecordInfoDto.getPageSize());
        model.setPage(attendanceRecordInfoDto.getCurrent());
        model.setId(attendanceRecordInfoDto.getAttendanceId());
        model.setUserId(attendanceRecordInfoDto.getUserId());
        result.setData(realTimeRecordInfoMapper.attendanceRealTimeQuery(model));
        return result;
    }

    /**
     * 考勤确认查询
     *
     * @param attendanceRecordInfoDto
     * @return
     */
    @Override
    public ComResult attendanceConfirmQuery(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel model = new AttendanceRecordModel();
        model.setPageSize(attendanceRecordInfoDto.getPageSize());
        model.setPage(attendanceRecordInfoDto.getCurrent());
        model.setStartDate(attendanceRecordInfoDto.getStartDate());
        model.setEndDate(attendanceRecordInfoDto.getEndDate());
        model.setGroupId(attendanceRecordInfoDto.getGroupId());
        model.setCustomerId(attendanceRecordInfoDto.getCustomerId());
        model.setStationId(attendanceRecordInfoDto.getStationId());
        model.setTeamId(attendanceRecordInfoDto.getTeamId());
        model.setUserName(attendanceRecordInfoDto.getUserName());
        model.setAttendanceConfirmStatus(attendanceRecordInfoDto.getAttendanceConfirmStatus());

        result.setData(attendanceRecordInfoMapper.attendanceConfirmQuery(model,JwtTokenUtil.getGlobalGroupId()));
        return result;
    }

    /**
     * 考勤下发确认
     *
     * @param attendanceRecordInfoDto
     * @return
     */
    @Override
    public ComResult attendanceConfirm(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        //1.批量更新状态
        ComResult<Object> result = ComResult.builder().success(true).message("下发成功!").build();

        List<Long> confirmList = new ArrayList<>();
        List<Long> userList = new ArrayList<>();

        //未全选
        if (attendanceRecordInfoDto.getIsAllSelected().equals(0L)) {
            confirmList.addAll(attendanceRecordInfoDto.getConfirmIdList());
            userList.addAll(attendanceRecordInfoDto.getUserIdList());
        }
        //全选
        else if (attendanceRecordInfoDto.getIsAllSelected().equals(1L)) {
            AttendanceRecordModel condition = new AttendanceRecordModel();
            condition.setStartDate(attendanceRecordInfoDto.getStartDate());
            condition.setEndDate(attendanceRecordInfoDto.getEndDate());
            condition.setGroupId(attendanceRecordInfoDto.getGroupId());
            condition.setCustomerId(attendanceRecordInfoDto.getCustomerId());
            condition.setStationId(attendanceRecordInfoDto.getStationId());
            condition.setTeamId(attendanceRecordInfoDto.getTeamId());
            condition.setAttendanceConfirmStatus(attendanceRecordInfoDto.getAttendanceConfirmStatus());

            //先根据条件查询
            for (AttendanceRecordInfo model : attendanceRecordInfoMapper.selectAttendanceConfirmList(condition,JwtTokenUtil.getGlobalGroupId())) {
                //判断查询记录中是否存在已下发的记录
                if (Constants.ConfirmStatus.UN_SEND.code.equals(model.getAttendanceConfirmStatus())) {
                    confirmList.add(model.getId());
                    userList.add(model.getUserId());
                } else {
                    result.setSuccess(false);
                    result.setCode(ResultCode.sch_confirm_list_failed.code);
                    result.setMessage(ResultCode.sch_confirm_list_failed.message);
                    return result;
                }
            }
        } else {
            result.setSuccess(false);
            result.setCode(ResultCode.sch_confirm_failed.code);
            result.setMessage(ResultCode.sch_confirm_failed.message);
            return result;
        }


        String batchNo = StringUtils.getBatchNo("A");
        if (confirmList.size() > 0) {
            int count = attendanceRecordInfoMapper.updateAttendanceConfirmStatus(confirmList, batchNo);
            if (count <= 0) {
                result.setSuccess(false);
                result.setCode(ResultCode.attendance_confirm_failed.code);
                result.setMessage(ResultCode.attendance_confirm_failed.message);
            }
        }
        //2.往tb_user_msg_info插入记录
        if (userList.size() > 0) {
            List<UserMsgInfo> msgs = new ArrayList<UserMsgInfo>();
            for (Long userId : userList) {
                UserMsgInfo msg = new UserMsgInfo();
                msg.setUserId(userId);
                msg.setMsgType(Constants.MsgType.ATTENDANCE.code);
                msg.setTitle(Constants.MsgType.ATTENDANCE.title);
                msg.setText(Constants.MsgType.ATTENDANCE.text);
                msg.setRelated(batchNo);
                msg.setCreateDate(LocalDateTime.now());
                msg.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                msg.setStatus(Constants.MsgStatus.UNCONFIRM.code);
                msgs.add(msg);
            }
            int count = attendanceRecordInfoMapper.insertUserMsg(msgs);
            if (count <= 0) {
                result.setSuccess(false);
                result.setCode(ResultCode.attendance_confirm_msg_insert_failed.code);
                result.setMessage(ResultCode.attendance_confirm_msg_insert_failed.message);
            }
        }
        return result;
    }

    /**
     * 导出出勤情况
     *
     * @return
     */
    @Override
    public ComResult outputAttendance() {
        return null;
    }

    /**
     * 查询在岗保安人员
     *
     * @param userDto@return
     */
    @Override
    public ComResult onguardSecurityQuery(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat formatterTime = new SimpleDateFormat("HH:mm:ss");
        UserModel user = new UserModel();
        user.setGroupId(userDto.getGroupId());
        user.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        user.setTeamDateStr(formatter.format(new Date()));
        user.setTeamTimeStr(formatterTime.format(new Date()));
        user.setHrNo(userDto.getHrNo());
        user.setUserName(userDto.getUserName());
        user.setPage(userDto.getCurrent());
        user.setPageSize(userDto.getPageSize());
        result.setData(userInfoMapper.getOnGuardUserList(user));
        return result;
    }

    /**
     * 随机考勤
     *
     * @return
     */
    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult randomAttendance(RandomRecordInfoDto randomRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("操作成功!").build();
        RandomRecordInfo randomRecordInfo = new RandomRecordInfo();
        randomRecordInfo.setUserId(randomRecordInfoDto.getUserId());
        randomRecordInfo.setLocalRecordId(randomRecordInfoDto.getLocalRecordId());
        randomRecordInfo.setRecordTime(LocalDateTime.now());
        randomRecordInfo.setMinuteStep(systemInfoMapper.selectAll().get(0).getDutyLeadTimeMinute());
        randomRecordInfo.setStatus(Constants.RandomCheckStatus.UNCHECKED.code);
        randomRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        randomRecordInfo.setCreateDate(LocalDateTime.now());
        if (randomRecordInfoMapper.insertSelective(randomRecordInfo) <= 0) {

            result.setSuccess(false);
            result.setCode(ResultCode.random_failed.code);
            result.setMessage(ResultCode.random_failed.message);
            return result;
        }

        //插入用户待发送消息
        UserMsgInfo userMsgInfo = new UserMsgInfo();
        userMsgInfo.setUserId(randomRecordInfoDto.getUserId());
        userMsgInfo.setMsgType(Constants.MsgType.RANDOM.code);
        userMsgInfo.setTitle(Constants.MsgType.RANDOM.title);
        userMsgInfo.setText(Constants.MsgType.RANDOM.text);
        userMsgInfo.setRelated(randomRecordInfoDto.getLocalRecordId().toString());
        userMsgInfo.setCreateDate(LocalDateTime.now());
        userMsgInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        userMsgInfo.setStatus(Constants.MsgStatus.UNSEND.code);
        if (userMsgInfoMapper.insertSelective(userMsgInfo) != 1) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.random_msg_failed.code);
            result.setMessage(ResultCode.random_msg_failed.message);
        }

        return result;
    }

    @Override
    public ComResult randomQuery(RandomRecordInfoDto randomRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        RandomRecordInfo randomRecordInfo = new RandomRecordInfo();
        randomRecordInfo.setId(randomRecordInfoDto.getId());
        result.setData(randomRecordInfoMapper.selectByPrimaryKey(randomRecordInfo));
        return result;
    }

}
