package com.chinaunicom.ams.service.impl;

import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.page.PageModel;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.poi.ValidationUtil;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.DateUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.AttendanceRecordInfoDto;
import com.chinaunicom.ams.dto.TeamDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.entity.*;
import com.chinaunicom.ams.mapper.AttendanceRecordInfoMapper;
import com.chinaunicom.ams.mapper.TeamInfoMapper;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.TeamService;
import com.github.pagehelper.Page;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Slf4j
@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamInfoMapper teamInfoMapper;
    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public ComResult userList(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        TeamInfoModel model = new TeamInfoModel();
        model.setTeamDateStr(teamDto.getTeamDateStr());
        model.setStartTimeStr(teamDto.getStartTimeStr());
        model.setEndTimeStr(teamDto.getEndTimeStr());
        model.setGroupId(teamDto.getGroupId());
        model.setCurrentGroupId(JwtTokenUtil.getGlobalGroupId());
        model.setPage(teamDto.getCurrent());
        model.setPageSize(teamDto.getPageSize());
        result.setData(userInfoMapper.getScheduleUserList(model));
        return result;
    }

    /**
     * 个人排班信息统计
     *
     * @param attendanceRecordInfoDto
     */
    @Override
    public ComResult userAttendanceList(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel model = new AttendanceRecordModel();
        model.setUserId(attendanceRecordInfoDto.getUserId());
        model.setTeamDateStr(attendanceRecordInfoDto.getTeamDateStr());
        model.setPage(attendanceRecordInfoDto.getCurrent());
        model.setPageSize(attendanceRecordInfoDto.getPageSize());
        List<AttendanceRecordInfo> teamDateList = attendanceRecordInfoMapper.selectTeamDateByUserId(model.getUserId());
        UserAttendanceModel userAttendanceModel = new UserAttendanceModel();
        userAttendanceModel.setTeamDateList(teamDateList);
        userAttendanceModel.setUserAttendanceList(attendanceRecordInfoMapper.listUserAttendance(model,JwtTokenUtil.getGlobalGroupId()));
        result.setData(userAttendanceModel);
        return result;
    }

    /**
     * 班组信息统计
     *
     * @param attendanceRecordInfoDto
     */
    @Override
    public ComResult attendanceStatistics(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
        attendanceRecordModel.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        attendanceRecordModel.setGroupId(attendanceRecordInfoDto.getGroupId());
        attendanceRecordModel.setTeamId(attendanceRecordInfoDto.getTeamId());
        attendanceRecordModel.setCustomerId(attendanceRecordInfoDto.getCustomerId());
        attendanceRecordModel.setStationId(attendanceRecordInfoDto.getStationId());
        attendanceRecordModel.setTeamDateStr(attendanceRecordInfoDto.getTeamDateStr());
        attendanceRecordModel.setUserName(attendanceRecordInfoDto.getUserName());
        attendanceRecordModel.setPage(attendanceRecordInfoDto.getCurrent() > 1 ? attendanceRecordInfoDto.getCurrent() - 1 : 0);
        attendanceRecordModel.setPageSize(attendanceRecordInfoDto.getPageSize() > 0 ? attendanceRecordInfoDto.getPageSize() : 0);
        attendanceRecordModel.setTeamCount(attendanceRecordInfoMapper.getTotalTeam(attendanceRecordModel));
        attendanceRecordModel.setCustomerCount(attendanceRecordInfoMapper.getTotalCustomer(attendanceRecordModel));
        attendanceRecordModel.setStationCount(attendanceRecordInfoMapper.getTotalStation(attendanceRecordModel));
        attendanceRecordModel.setUserCount(attendanceRecordInfoMapper.getTotalUser(attendanceRecordModel));
        List<UserModel> list = userInfoMapper.getUserList(attendanceRecordModel).getList();
        attendanceRecordModel.setUserModelList(list);
        result.setData(attendanceRecordModel);
        return result;
    }

    @Override
    public ComResult addTeamInfo(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        TeamInfo teamInfo = new TeamInfo();
        teamInfo.setTeamName(teamDto.getTeamName());
        teamInfo.setStationId(teamDto.getStationId());
        teamInfo.setStartTime(StringUtils.parseStrToLocalTime(teamDto.getStartTimeStr()));
        teamInfo.setEndTime(StringUtils.parseStrToLocalTime(teamDto.getEndTimeStr()));
        teamInfo.setRemark(teamDto.getRemark());
        teamInfo.setCreateDate(LocalDateTime.now());
        teamInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        teamInfo.setHours(new BigDecimal(teamDto.getHours() == null ? "0" : teamDto.getHours()));
        teamInfo.setIsCheck(teamDto.getIsCheck());
        if (teamInfoMapper.insertSelective(teamInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            result.setSuccess(false);
            result.setCode(ResultCode.create_team_failed.code);
            result.setMessage(ResultCode.create_team_failed.message);
        }
        return result;
    }

    @Override
    public ComResult editTeam(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("编辑成功!").build();
        TeamInfo teamInfo = teamInfoMapper.selectByPrimaryKey(teamDto.getId());
        teamInfo.setTeamName(teamDto.getTeamName());
        teamInfo.setStationId(teamDto.getStationId());
        teamInfo.setStartTime(StringUtils.parseStrToLocalTime(teamDto.getStartTimeStr()));
        teamInfo.setEndTime(StringUtils.parseStrToLocalTime(teamDto.getEndTimeStr()));
        teamInfo.setHours(new BigDecimal(teamDto.getHours() == null ? "0" : teamDto.getHours()));
        teamInfo.setIsCheck(teamDto.getIsCheck());
        teamInfo.setRemark(teamDto.getRemark());
        if (teamInfoMapper.updateByPrimaryKeySelective(teamInfo) <= 0) {

            result.setSuccess(false);
            result.setCode(ResultCode.edit_team_failed.code);
            result.setMessage(ResultCode.edit_team_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryTeamInfo(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        //根据id查询班组信息
        if (StringUtils.isNull(teamDto.getTeamDateStr())) {
            TeamInfo teamInfo = teamInfoMapper.selectByPrimaryKey(teamDto.getId());
            result.setData(teamInfo);
        } else {
            //根据班组ID和排班日期查询当班次人员信息
            AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
            attendanceRecordModel.setTeamId(teamDto.getId());
            attendanceRecordModel.setTeamDateStr(teamDto.getTeamDateStr());
            attendanceRecordModel.setUserModelList(userInfoMapper.getUserList(attendanceRecordModel).getList());
            result.setData(attendanceRecordModel);
        }
        return result;
    }

    @Override
    public ComResult listTeamInfo(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        TeamInfoModel model = new TeamInfoModel();
        model.setPage(teamDto.getCurrent());
        model.setPageSize(teamDto.getPageSize());
        model.setGroupId(JwtTokenUtil.getGlobalGroupId());
        model.setStationId(teamDto.getStationId());
        model.setCustomerId(teamDto.getCustomerId());
        result.setData(teamInfoMapper.listTeamInfo(model));
        return result;
    }

    @Override
    public ComResult deleteTeam(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();
        if (teamInfoMapper.selectIsUsedByShift(teamDto.getId()) > 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.used_team_failed.code);
            result.setMessage(ResultCode.used_team_failed.message);
        } else if (teamInfoMapper.deleteByPrimaryKey(teamDto.getId()) != 1) {

            result.setSuccess(false);
            result.setCode(ResultCode.delete_team_failed.code);
            result.setMessage(ResultCode.delete_team_failed.message);
        }
        return result;
    }

    /**
     * 移除排班信息
     *
     * @param attendanceRecordInfoDto
     */
    @Override
    public ComResult deleteAttendanceInfo(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();
        AttendanceRecordModel model = new AttendanceRecordModel();
        model.setTeamId(attendanceRecordInfoDto.getTeamId());
        model.setUserId(attendanceRecordInfoDto.getUserId());
        model.setTeamDateStr(attendanceRecordInfoDto.getTeamDateStr());
        if (teamInfoMapper.deleteAttendanceInfo(model) != 1) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            result.setSuccess(false);
            result.setCode(ResultCode.delete_attendance_failed.code);
            result.setMessage(ResultCode.delete_attendance_failed.message);
        }
        return result;
    }

    /**
     * 排班预览查询
     */
    @Override
    public ComResult scheduleQuery(AttendanceRecordInfoDto attendanceRecordInfoDto) {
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
        model.setTeamConfirmStatus(attendanceRecordInfoDto.getTeamConfirmStatus());
        model.setUserName(attendanceRecordInfoDto.getUserName());
        model.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        model.setImportName(attendanceRecordInfoDto.getImportName());
        model.setImportStartDate(attendanceRecordInfoDto.getImportStartDate());
        model.setImportEndDate(attendanceRecordInfoDto.getImportEndDate());
        model.setRecordType(attendanceRecordInfoDto.getRecordType());
        result.setData(attendanceRecordInfoMapper.scheduleQuery(model));
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult scheduleDelete(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();

        if (null != attendanceRecordInfoDto.getShiftList() && attendanceRecordInfoDto.getShiftList().size() > 200){
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.too_many_delete_failed.code);
            result.setMessage(ResultCode.too_many_delete_failed.message);
        }
        else {
            for (Long id : attendanceRecordInfoDto.getShiftList()) {
                if (attendanceRecordInfoMapper.deleteShiftById(id) != 1) {
                    //回滚事务
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                    result.setSuccess(false);
                    result.setCode(ResultCode.delete_attendance_failed.code);
                    result.setMessage(ResultCode.delete_attendance_failed.message);
                }
            }
        }

        return result;
    }

    /**
     * 排班下发确认
     *
     * @param attendanceRecordInfoDto
     */
    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult scheduleConfirm(AttendanceRecordInfoDto attendanceRecordInfoDto) {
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
            condition.setTeamConfirmStatus(attendanceRecordInfoDto.getTeamConfirmStatus());

            //先根据条件查询
            for (AttendanceRecordInfo model : attendanceRecordInfoMapper.selectTeamConfirmList(condition,JwtTokenUtil.getGlobalGroupId()).getList()) {
                //判断查询记录中是否存在已下发的记录
                if (model.getTeamConfirmStatus().equals(Constants.ConfirmStatus.UN_SEND.code)) {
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

        //1.批量更新状态
        String batchNo = StringUtils.getBatchNo("T");
        if (confirmList.size() > 0) {
            if (confirmList.size() > Constants.MAX_INPUT_COUNT){
                result.setSuccess(false);
                result.setCode(ResultCode.too_max_confirm_failed.code);
                result.setMessage(ResultCode.too_max_confirm_failed.message);
                return result;
            }

            int count = attendanceRecordInfoMapper.updateTeamConfirmStatus(confirmList, batchNo);
            if (count <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.sch_confirm_failed.code);
                result.setMessage(ResultCode.sch_confirm_failed.message);
                return result;
            }
        }
        //2.user_msg插入数据
        /*
        if (userList.size() > 0) {

            List<UserMsgInfo> msgs = new ArrayList<UserMsgInfo>();
            for (Long userId : userList) {
                UserMsgInfo msg = new UserMsgInfo();
                msg.setUserId(userId);
                msg.setMsgType(Constants.MsgType.TEAM.code);
                msg.setTitle(Constants.MsgType.TEAM.title);
                msg.setText(Constants.MsgType.TEAM.text);
                msg.setRelated(batchNo);
                msg.setCreateDate(LocalDateTime.now());
                msg.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                msg.setStatus(Constants.MsgStatus.UNSEND.code);
                msgs.add(msg);
            }

            int count = attendanceRecordInfoMapper.insertUserMsg(msgs);
            if (count <= 0) {
                //回滚事务
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

                result.setSuccess(false);
                result.setCode(ResultCode.sch_confirm_msg_insert_failed.code);
                result.setMessage(ResultCode.sch_confirm_msg_insert_failed.message);
            }
        }*/

        return result;
    }

    @Override
    public ComResult queryTeamByDay(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
        attendanceRecordModel.setPage(attendanceRecordInfoDto.getCurrent());
        attendanceRecordModel.setPageSize(attendanceRecordInfoDto.getPageSize());
        attendanceRecordModel.setTeamDateStr(attendanceRecordInfoDto.getTeamDateStr());
        attendanceRecordModel.setUserId(attendanceRecordInfoDto.getUserId());
        result.setData(attendanceRecordInfoMapper.selectTeamInfoByDay(attendanceRecordModel));

        return result;
    }

    @Override
    public ComResult queryTeamByTotal(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        Map<String, Object> data = new HashMap<>();
        AttendanceRecordModel attendanceRecordModel = new AttendanceRecordModel();
        attendanceRecordModel.setUserId(attendanceRecordInfoDto.getUserId());
        attendanceRecordModel.setStartDate(attendanceRecordInfoDto.getStartDate());
        attendanceRecordModel.setEndDate(attendanceRecordInfoDto.getEndDate());

        data.put("teamDateList", attendanceRecordInfoMapper.selectTeamDateByUserIdAndDate(attendanceRecordModel));
        result.setData(data);

        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult scheduling(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("排班成功!").build();
        List<Long> userList = attendanceRecordInfoDto.getUserIdList();
        if (userList.size() > 0) {
            for (Long userId : userList) {
                AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                attendanceRecordInfo.setUserId(userId);
                attendanceRecordInfo.setTeamId(attendanceRecordInfoDto.getTeamId());
                attendanceRecordInfo.setRecordType(attendanceRecordInfoDto.getRecordType() != null ? attendanceRecordInfoDto.getRecordType() : Constants.ShiftType.NORMAL.code);
                attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                attendanceRecordInfo.setHours(teamInfoMapper.selectByPrimaryKey(attendanceRecordInfoDto.getTeamId()).getHours());
                attendanceRecordInfo.setTeamDate(StringUtils.parseStrToLocalDate(attendanceRecordInfoDto.getTeamDateStr(), "yyyy-MM-dd"));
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

    /**
     * 调班
     *
     * @param attendanceRecordInfoDto
     * @return
     */
    @Override
    public ComResult changeShift(AttendanceRecordInfoDto attendanceRecordInfoDto) {
        //1.往请假表插入一条数据

        //2.修改排班表考勤状态 请假
        //3.排班表新增一条数据 排班类型为调班
        ComResult<Object> result = ComResult.builder().success(true).message("调班成功!").build();
        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
        attendanceRecordInfo.setUserId(attendanceRecordInfoDto.getUserId());
        attendanceRecordInfo.setTeamId(attendanceRecordInfoDto.getTeamId());
        attendanceRecordInfo.setRecordType(Constants.ShiftType.CHANGE.code);
        attendanceRecordInfo.setTeamDate(attendanceRecordInfoDto.getTeamDate());
        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        if (attendanceRecordInfoMapper.insertSelective(attendanceRecordInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            result.setSuccess(false);
            result.setCode(ResultCode.shift_team_failed.code);
            result.setMessage(ResultCode.shift_team_failed.message);
        }
        return result;
    }

    @Override
    public ComResult scheduleBatchImport(String month, MultipartFile file) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("导入成功!");

        try {
            ExcelImportResult<ImportAttendanceModel> importResult = EasyPoiUtils.importExcel(file.getInputStream(),
                    0, 1, true, new Class[]{ValidGroup.ImportAttendance.class}, ImportAttendanceModel.class);

            // 获取导入的表头进行验证
            String[] headerColumns = EasyPoiUtils.getHeaderColumns(importResult.getWorkbook(), 0, 0);
            List errorHeader = new ArrayList();
            Set<String> headerNames = ValidationUtil.getExcelAnnotation(ImportAttendanceModel.class);
            for (String headerColumn : headerColumns) {
                if (!StringUtils.isNull(headerColumn) && !headerNames.contains(headerColumn)) {
                    errorHeader.add(headerColumn);
                }
            }
            if (!errorHeader.isEmpty()) {
                resultBuilder
                        .success(false)
                        .code(ResultCode.create_batch_sche_failed.code)
                        .message("无效的表头 [" + String.join(",", errorHeader) + "]");
                return resultBuilder.build();
            }

            if (ObjectUtils.isEmpty(importResult.getList()) && ObjectUtils.isEmpty(importResult.getFailList())) {
                resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message("导入文件内容为空！");
            } else if (importResult.isVerifyFail()) {
                // 验证失败: 获取第一行的
                String validateErrMsg = ValidationUtil.getValidateErrMsg(ImportUserModel.class, importResult.getFailList().get(0).getErrorMsg());
                resultBuilder
                        .success(false)
                        .code(ResultCode.create_batch_sche_failed.code)
                        .message(validateErrMsg);
            } else {

                if (month.isEmpty() || month == null) {
                    resultBuilder
                            .success(false)
                            .code(ResultCode.create_batch_sche_failed.code)
                            .message("月份未选择！");
                }

                List<AttendanceRecordInfo> list = new ArrayList<AttendanceRecordInfo>();

                for (ImportAttendanceModel model : importResult.getList()) {

                    TeamInfoModel teamInfoModel = new TeamInfoModel();
                    teamInfoModel.setCustomerName(model.getCustomerName().trim());
                    teamInfoModel.setStationName(model.getStationName().trim());
                    teamInfoModel.setTeamName(model.getTeamName().trim());
                    List<TeamInfoModel> tList = teamInfoMapper.selectTeamInfo(teamInfoModel);
                    if (tList.size() != 1) {
                        resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message("员工【" +model.getUserName() + "】的【" + model.getTeamName() + "】，该班别不存在！");
                        return resultBuilder.build();
                    }
                    Long userId = 0L;
                    List<Long> userIdList = userInfoMapper.selectUserIdByHrNoAndName(model.getHrNo().trim(),model.getUserName().trim());
                    if (userIdList.size() > 1) {
                        resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message(model.getHrNo() + ":" + "该员工号不唯一！");
                        return resultBuilder.build();
                    } else if (userIdList.size() < 1) {
                        resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message(model.getHrNo() + ":" + "该员工号不存在！");
                        return resultBuilder.build();
                    } else {
                        userId = userIdList.get(0);
                    }
                    BigDecimal hours = teamInfoMapper.selectByPrimaryKey(tList.get(0).getId()).getHours();

                    if (("1").equals(model.getCheck1()) || ("2").equals(model.getCheck1())) {

                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck1()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 1), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck2()) || ("2").equals(model.getCheck2())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck2()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 2), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck3()) || ("2").equals(model.getCheck3())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck3()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 3), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck4()) || ("2").equals(model.getCheck4())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck4()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());

                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 4), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck5()) || ("2").equals(model.getCheck5())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck5()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());

                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 5), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck6()) || ("2").equals(model.getCheck6())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck6()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 6), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck7()) || ("2").equals(model.getCheck7())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck7()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 7), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck8()) || ("2").equals(model.getCheck8())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck8()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 8), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck9()) || ("2").equals(model.getCheck9())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck9()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 9), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck10()) || ("2").equals(model.getCheck10())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck10()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 10), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck11()) || ("2").equals(model.getCheck11())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck11()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 11), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck12()) || ("2").equals(model.getCheck12())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck12()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 12), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck13()) || ("2").equals(model.getCheck13())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck13()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 13), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck14()) || ("2").equals(model.getCheck14())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck14()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 14), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck15()) || ("2").equals(model.getCheck15())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck15()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 15), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck16()) || ("2").equals(model.getCheck16())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck16()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 16), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck17()) || ("2").equals(model.getCheck17())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck17()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 17), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck18()) || ("2").equals(model.getCheck18())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck18()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 18), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck19()) || ("2").equals(model.getCheck19())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck19()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 19), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck20()) || ("2").equals(model.getCheck20())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck20()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 20), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck21()) || ("2").equals(model.getCheck21())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck21()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 21), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck22()) || ("2").equals(model.getCheck22())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck22()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 22), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck23()) || ("2").equals(model.getCheck23())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck23()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 23), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck24()) || ("2").equals(model.getCheck24())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck24()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 24), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck25()) || ("2").equals(model.getCheck25())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck25()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 25), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck26()) || ("2").equals(model.getCheck26())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck26()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 26), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck27()) || ("2").equals(model.getCheck27())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck27()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 27), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck28()) || ("2").equals(model.getCheck28())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck28()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 28), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck29()) || ("2").equals(model.getCheck29())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck29()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 29), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck30()) || ("2").equals(model.getCheck30())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck30()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 30), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                    if (("1").equals(model.getCheck31()) || ("2").equals(model.getCheck31())) {
                        AttendanceRecordInfo attendanceRecordInfo = new AttendanceRecordInfo();
                        attendanceRecordInfo.setTeamId(tList.get(0).getId());
                        attendanceRecordInfo.setUserId(userId);
                        attendanceRecordInfo.setRecordType(("1").equals(model.getCheck31()) ? Constants.ShiftType.NORMAL.code : Constants.ShiftType.ADD.code);
                        attendanceRecordInfo.setTeamConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setAttendanceConfirmStatus(Constants.ConfirmStatus.UN_SEND.code);
                        attendanceRecordInfo.setHours(hours);
                        attendanceRecordInfo.setOnDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setOffDutyStatus(Constants.CheckDutyStatus.UNCHECKED.code);
                        attendanceRecordInfo.setCreateDate(LocalDateTime.now());
                        attendanceRecordInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
                        attendanceRecordInfo.setTeamDate(DateUtil.formatStringToLocalDate(String.format("%s-%02d", month, 31), DatetimePattern.CHINA_FORMAT_DAY1));
                        list.add(attendanceRecordInfo);
                    }
                }
                int count = attendanceRecordInfoMapper.insertBatch(list);
                if (count <= 0) {
                    resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message(ResultCode.create_batch_sche_failed.message);
                } else {
                    resultBuilder.data(count);
                }
            }
        } catch (Exception e) {
            resultBuilder.success(false).code(ResultCode.create_batch_sche_failed.code).message(ResultCode.create_batch_sche_failed.message);
            e.printStackTrace();
        }

        return resultBuilder.build();
    }


    @Override
    public OutputTeamSelectionModel teamSheet() {

        OutputTeamSelectionModel model = new OutputTeamSelectionModel();


        Map<String, List<String>> areaMap = new LinkedHashMap<>();

        //父级菜单
        List<String> fatherList = new ArrayList();

        //驻点信息
        List<CustomerModel> customerList = attendanceRecordInfoMapper.selectCustomerSheet();
        List<String> customers = new ArrayList<>();

        for (CustomerModel customer : customerList) {
            //岗位信息
            List<String> stations = new ArrayList();
            List<StationInfoModel> stationList = attendanceRecordInfoMapper.selectStationSheet(customer.getId());
            for (StationInfoModel station : stationList) {

                //班组信息
                List<String> teams = new ArrayList();
                List<TeamInfoModel> teamList = attendanceRecordInfoMapper.selectTeamSheet(station.getId());

                for (TeamInfoModel team : teamList) {

                    teams.add(team.getTeamName());
                }

                stations.add(station.getStationName());
                areaMap.put("s" + station.getId().toString() + "_" + station.getStationName(), teams);

                if (teams.size() > 0) {
                    fatherList.add("s" + station.getId().toString() + "_" + station.getStationName());
                }
            }

            customers.add(customer.getCustomerName());
            areaMap.put("c" + customer.getId().toString() + "_" + customer.getCustomerName(), stations);

            fatherList.add("c" + customer.getId().toString() + "_" + customer.getCustomerName());
        }


        model.setCustomerMenu(customers);
        model.setFatherMenu(fatherList);
        model.setTeamMap(areaMap);


        return model;
    }


    @Override
    public Map<String, List<String>> getTeamSheetTemp() {

        Map<String, List<String>> areaList = new LinkedHashMap<>();

        List<String> firstAreaNames = new ArrayList();

        //驻点信息
        List<CustomerModel> customerList = attendanceRecordInfoMapper.selectCustomerSheet();
        Map<Long, String> customerMap = new LinkedHashMap<>();

        for (CustomerModel customer : customerList) {
            customerMap.put(customer.getId(), customer.getCustomerName());
            firstAreaNames.add(customer.getCustomerName());
        }
        areaList.put("驻点", firstAreaNames);

        //岗位信息
        Map<Long, String> stationMap = new LinkedHashMap<>();
        for (Long customerId : customerMap.keySet()) {

            List<StationInfoModel> stationList = attendanceRecordInfoMapper.selectStationSheet(customerId);
            List<String> stationNames = new ArrayList();
            for (StationInfoModel station : stationList) {

                stationMap.put(station.getId(), station.getStationName());
                stationNames.add(station.getStationName());
            }

            if (stationNames.size() > 0) {
                areaList.put(customerMap.get(customerId), stationNames);
            }
        }

        //班组信息
        Map<Long, String> teamMap = new LinkedHashMap<>();
        for (Long stationId : stationMap.keySet()) {

            List<TeamInfoModel> teamList = attendanceRecordInfoMapper.selectTeamSheet(stationId);
            List<String> teamNames = new ArrayList();
            for (TeamInfoModel team : teamList) {

                teamMap.put(team.getId(), team.getTeamName());
                teamNames.add(team.getTeamName());
            }

            if (teamNames.size() > 0) {
                areaList.put(stationMap.get(stationId), teamNames);
            }
        }

        return areaList;

    }


}
