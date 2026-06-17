package com.chinaunicom.ams.service.impl;

import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.poi.ValidationUtil;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.EncodeUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.entity.AppLoginInfo;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.mapper.AppLoginInfoMapper;
import com.chinaunicom.ams.mapper.AttendanceRecordInfoMapper;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.DataService;
import com.chinaunicom.ams.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserInfoMapper userInfoMapper;
    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;
    @Autowired
    private AppLoginInfoMapper appLoginInfoMapper;
    @Resource
    private DataService dataService;


    @Override
    public ComResult login(UserDto userDto) {

        ComResult<Object> result = ComResult.builder().success(true).message("登录成功!").build();

        List<UserInfo> userInfos = userInfoMapper.selectEffectiveUserByLoginNo(userDto.getLoginNo());

        if (null == userInfos || userDto.getLoginNo() == null || userInfos.isEmpty() || userDto.getLoginNo().isEmpty()) {
            // 用户名错误
            result.setSuccess(false);
            result.setCode(ResultCode.invalid_user_no.code);
            result.setMessage(ResultCode.invalid_user_no.message);
            return result;
        }
        UserInfo loginUser = userInfos.get(0);
        //验证状态
        if (Long.valueOf(loginUser.getStatus()).equals(Constants.UserStatus.LOCKED.code)) {
            result.setSuccess(false);
            result.setCode(ResultCode.user_locked.code);
            result.setMessage(ResultCode.user_locked.message);
            return result;
        }

        //验证密码
        //初次登陆
        if (Constants.INIT_PWD.equals(loginUser.getPassword())) {

            if (loginUser.getPassword().equals(EncodeUtil.MD5_encrypt16(userDto.getPassword()))) {
                result.setCode(ResultCode.need_change_password.code);
                result.setMessage(ResultCode.need_change_password.message);
            } else {
                result.setSuccess(false);
                result.setCode(ResultCode.invalid_password.code);
                result.setMessage(ResultCode.invalid_password.message);
                return result;
            }
        }
        //非初次登陆
        else if (!loginUser.getPassword().equals(EncodeUtil.MD5_encrypt16(userDto.getPassword()))) {
            result.setSuccess(false);
            result.setCode(ResultCode.invalid_password.code);
            result.setMessage(ResultCode.invalid_password.message);
            return result;
        }

        // 组装返回信息
        Map<String, Object> map = new HashMap<>();
        map.put("userInfo", loginUser);
        loginUser.setUserOptions(dataService.selectUserOptions(Math.toIntExact(loginUser.getId())));

        // 封装Token
        String token = null;
        try {
            token = JwtTokenUtil.createJWT(loginUser.getId(), loginUser.getGroupId());
        } catch (Exception e) {
            result.setSuccess(false);
            result.setCode(ResultCode.login_failed.code);
            result.setMessage(ResultCode.login_failed.message);
            return result;
        }
        map.put("token", token);
        result.setData(map);
        return result;
    }

    @Override
    public ComResult currentUser() {
        Map<String, Object> data = new HashMap<>();
        List<UserModel> userModels = userInfoMapper.queryLoginInfoByUserId(JwtTokenUtil.getGlobalUserId());
        UserModel currentUserModel = userModels.get(0);
        currentUserModel.setUserOptions(dataService.selectUserOptions(Math.toIntExact(currentUserModel.getId())));
        data.put("currentUser", currentUserModel);
        return ComResult.builder()
                .success(true)
                .message("修改成功!")
                .data(data)
                .build();
    }

    @Override
    public ComResult list(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        UserModel user = new UserModel();
        if (userDto.getStatus() != null && userDto.getStatus() >= 0) {
            user.setStatus(userDto.getStatus());
        }
        user.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        user.setGroupId(userDto.getGroupId());
        user.setHrLevel(userDto.getHrLevel());
        user.setHrNo(userDto.getHrNo());
        user.setIdCard(userDto.getIdCard());
        user.setUserName(userDto.getUserName());
        user.setPage(userDto.getCurrent());
        user.setPageSize(userDto.getPageSize());
        IPageInfo<UserModel> page = userInfoMapper.selectByCondition(user);
        if (null != page && null != page.getList() && !page.getList().isEmpty()) {
            for (UserModel userModel : page.getList()) {
                userModel.setRoles(dataService.selectUserRoles(Math.toIntExact(userModel.getId())));
            }
        }

        result.setData(page);
        return result;
    }


    @Override
    public ComResult listUserByName(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        String userName = userDto.getUserName();
        result.setData(userInfoMapper.selectUserInfoByName(userName));
        return result;
    }

    @Override
    public ComResult createUser(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        //验证是否存在userNo,目前验证身份证、hrNo
        if (existUserNo(userDto.getIdCard().trim()) || existHrNo(userDto.getHrNo().trim())) {
            {
                result.setSuccess(false);
                result.setCode(ResultCode.exist_user_no.code);
                result.setMessage(ResultCode.exist_user_no.message);
                return result;
            }
        }

        UserInfo userInfo = new UserInfo();
        userInfo.setHrNo(userDto.getHrNo().trim());
        userInfo.setHrLevel(userDto.getHrLevel().trim());
        userInfo.setLoginNo(userDto.getIdCard().trim());//默认身份证号作为登录名
        userInfo.setUserName(userDto.getUserName().trim());
        //通过身份证号获取年龄
        userInfo.setAge(((Integer) StringUtils.getAgeByIdCard(userDto.getIdCard().trim())).longValue());
        //通过身份证号获取性别
        userInfo.setSex(StringUtils.getGenderByIdCard(userDto.getIdCard().trim()));
        userInfo.setGroupId(userDto.getGroupId());
        userInfo.setIdCard(userDto.getIdCard().trim());
        userInfo.setPhone(userDto.getPhone().trim());
        userInfo.setPassword(Constants.INIT_PWD);
        userInfo.setCreatedBy(JwtTokenUtil.getGlobalUserId());
        userInfo.setCreatedDate(LocalDateTime.now());
        userInfo.setStatus(Constants.UserStatus.UNLOCKED.code);
        if (userInfoMapper.insertSelective(userInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.create_failed.code);
            result.setMessage(ResultCode.create_failed.message);
        }

        return result;
    }

    @Override
    public ComResult deleteUser(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("用户删除成功!").build();

        //判断是否已经有用户排班数据 && 判断用户是否已经使用过App
        if (attendanceRecordInfoMapper.selectCountByUserId(userDto.getId()) > 0L || appLoginInfoMapper.selectCountByUserId(userDto.getId()) > 0L) {
            result.setSuccess(false);
            result.setCode(ResultCode.user_used_failed.code);
            result.setMessage(ResultCode.user_used_failed.message);
            return result;
        }

        if (userInfoMapper.deleteByPrimaryKey(userDto.getId()) <= 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.delete_user_failed.code);
            result.setMessage(ResultCode.delete_user_failed.message);
        }
        return result;
    }

    @Override
    public ComResult resetPassword(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("重置成功!").build();
        UserInfo oldUser = userInfoMapper.selectByPrimaryKey(userDto.getId());
        oldUser.setPassword(Constants.INIT_PWD);

        if (userInfoMapper.updateByPrimaryKeySelective(oldUser) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.reset_pwd_failed.code);
            result.setMessage(ResultCode.reset_pwd_failed.message);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult changeStatus(UserDto userDto) throws Exception {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();

        UserInfo oldUser = userInfoMapper.selectByPrimaryKey(userDto.getId());
        oldUser.setStatus(userDto.getStatus());

        if (userInfoMapper.updateByPrimaryKeySelective(oldUser) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            if (userDto.getStatus().equals(Constants.UserStatus.LOCKED.code)) {
                result.setCode(ResultCode.lock_failed.code);
                result.setMessage(ResultCode.lock_failed.message);
            }
            if (userDto.getStatus().equals(Constants.UserStatus.UNLOCKED.code)) {
                result.setCode(ResultCode.unlock_failed.code);
                result.setMessage(ResultCode.unlock_failed.message);
            }
        }
        return result;
    }

    @Override
    public ComResult editUser(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("保存成功!").build();
        UserInfo userInfo = userInfoMapper.selectByPrimaryKey(userDto.getId());
        userInfo.setHrLevel(userDto.getHrLevel());
        userInfo.setLoginNo(userDto.getLoginNo());
        userInfo.setUserName(userDto.getUserName());
        userInfo.setHrNo(userDto.getHrNo());
        //通过身份证号获取年龄
        userInfo.setAge(((Integer) StringUtils.getAgeByIdCard(userDto.getIdCard().trim())).longValue());
        //通过身份证号获取性别
        userInfo.setSex(StringUtils.getGenderByIdCard(userDto.getIdCard().trim()));
        userInfo.setGroupId(userDto.getGroupId());
        userInfo.setIdCard(userDto.getIdCard());
        userInfo.setPhone(userDto.getPhone());
        userInfo.setPassword(userDto.getPassword());
        userInfo.setStatus(userDto.getStatus());

        if (userInfoMapper.updateByPrimaryKeySelective(userInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.edit_failed.code);
            result.setMessage(ResultCode.edit_failed.message);
        }
        return result;
    }

    @Override
    public ComResult editPassword(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("保存成功!").build();
        UserInfo user = userInfoMapper.selectByPrimaryKey(userDto.getId());

        //修改初始密码
        if (Constants.INIT_PWD.equals(user.getPassword())) {
            if (!user.getPassword().equals(EncodeUtil.MD5_encrypt16(userDto.getOldPassword()))) {
                result.setSuccess(false);
                result.setCode(ResultCode.error_pwd_failed.code);
                result.setMessage(ResultCode.error_pwd_failed.message);
                return result;
            }
        }
        //原密码不正确
        if (!user.getPassword().equals(EncodeUtil.MD5_encrypt16(userDto.getOldPassword()))) {
            result.setSuccess(false);
            result.setCode(ResultCode.error_pwd_failed.code);
            result.setMessage(ResultCode.error_pwd_failed.message);
            return result;
        }
        //新密码与初始密码相同
        if (Constants.INIT_PWD.equals(EncodeUtil.MD5_encrypt16(userDto.getNewPassword()))) {
            result.setSuccess(false);
            result.setCode(ResultCode.error_init_pwd_failed.code);
            result.setMessage(ResultCode.error_init_pwd_failed.message);
            return result;
        }
        user.setPassword(EncodeUtil.MD5_encrypt16(userDto.getNewPassword()));

        if (userInfoMapper.updateByPrimaryKeySelective(user) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.edit_pwd_failed.code);
            result.setMessage(ResultCode.edit_pwd_failed.message);
        }

        return result;
    }


    @Override
    public ComResult importUser(MultipartFile file) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("导入成功!");
        try {
            ExcelImportResult<ImportUserModel> importResult = EasyPoiUtils.importExcel(file.getInputStream(),
                    0, 1, true, new Class[]{ValidGroup.ImportUser.class}, ImportUserModel.class);

            // 获取导入的表头进行验证
            String[] headerColumns = EasyPoiUtils.getHeaderColumns(importResult.getWorkbook(), 0, 0);
            List errorHeader = new ArrayList();
            Set<String> headerNames = ValidationUtil.getExcelAnnotation(ImportUserModel.class);
            for (String headerColumn : headerColumns) {
                if (!StringUtils.isNull(headerColumn) && !headerNames.contains(headerColumn)) {
                    errorHeader.add(headerColumn);
                }
            }
            if (!errorHeader.isEmpty()) {
                resultBuilder
                        .success(false)
                        .code(ResultCode.create_batch_user_failed.code)
                        .message("无效的表头 [" + String.join(",", errorHeader) + "]");
                return resultBuilder.build();
            }

            if (ObjectUtils.isEmpty(importResult.getList()) && ObjectUtils.isEmpty(importResult.getFailList())) {
                resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message("导入文件内容为空！");
            } else if (importResult.isVerifyFail()) {
                // 验证失败: 获取第一行的
                String validateErrMsg = ValidationUtil.getValidateErrMsg(ImportUserModel.class, importResult.getFailList().get(0).getErrorMsg());
                resultBuilder
                        .success(false)
                        .code(ResultCode.create_batch_user_failed.code)
                        .message(validateErrMsg);
            } else {
                List<UserInfo> list = new ArrayList<>();
                for (ImportUserModel user : importResult.getList()) {
                    //1.判断用户是否存在（判断身份证、hrNo是否存在）
                    if (existUserNo(user.getIdCard().trim()) || existHrNo(user.getHrNo().trim())) {
                        resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message(user.getIdCard() + ":该身份证或员工号已存在！");
                        return resultBuilder.build();
                    }

                    UserInfo userInfo = new UserInfo();
                    userInfo.setHrNo(user.getHrNo().trim());
                    userInfo.setHrLevel(user.getHrLevel().trim());
                    userInfo.setLoginNo(user.getIdCard().trim());
                    userInfo.setUserName(user.getUserName().trim());
                    //通过身份证号获取年龄
                    userInfo.setAge(((Integer) StringUtils.getAgeByIdCard(user.getIdCard().trim())).longValue());
                    //通过身份证号获取性别
                    userInfo.setSex(StringUtils.getGenderByIdCard(user.getIdCard().trim()));
                    userInfo.setGroupId(StringUtils.getIdByString(user.getGroupName().trim()));
                    userInfo.setIdCard(user.getIdCard().trim());
                    userInfo.setPhone(user.getPhone().trim());
                    userInfo.setPassword(Constants.INIT_PWD);
                    userInfo.setCreatedBy(JwtTokenUtil.getGlobalUserId());
                    userInfo.setCreatedDate(LocalDateTime.now());
                    userInfo.setStatus(Constants.UserStatus.UNLOCKED.code);

                    list.add(userInfo);
                }
                int count = userInfoMapper.insertBatch(list);
                if (count <= 0) {
                    resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message(ResultCode.create_batch_user_failed.message);
                } else {
                    resultBuilder.data(count);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message(ResultCode.create_batch_user_failed.message);
        }

        return resultBuilder.build();
    }

    @Override
    public ComResult editGroupId(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("保存成功!").build();

        UserInfo userInfo = userInfoMapper.selectByPrimaryKey(userDto.getId());
        userInfo.setGroupId(userDto.getGroupId());
        if (userInfoMapper.updateByPrimaryKeySelective(userInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.edit_failed.code);
            result.setMessage(ResultCode.edit_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryUserStationDetails(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(userInfoMapper.selectStationDetails(userDto.getId()));
        return result;
    }

    /**
     * 获取人事模板动态数据
     */
    @Override
    public Map<Integer, String[]> getUserBatchTemp() {
        Map<Integer, String[]> dorpListMapping = new HashMap<>();
        List<String> groupList = new ArrayList<String>();
        List<String> hrLevelList = new ArrayList<String>();
        List<GroupInfoModel> groupModels = attendanceRecordInfoMapper.selectGroupSheet();
        List<HrLevelModel> hrLevelModels = attendanceRecordInfoMapper.selectHrLevelSheet();
        if (groupModels.size() > 0) {
            for (GroupInfoModel model : groupModels) {
                groupList.add(model.getGroupName());
            }
        }
        if (hrLevelModels.size() > 0) {
            for (HrLevelModel model : hrLevelModels) {
                hrLevelList.add(model.getLevel());
            }
        }
        dorpListMapping.put(4, groupList.toArray(new String[groupList.size()]));
        dorpListMapping.put(5, hrLevelList.toArray(new String[hrLevelList.size()]));
        return dorpListMapping;
    }


    private boolean existUserNo(String userNo) {
        UserInfo userInfo = new UserInfo();
        userInfo.setLoginNo(userNo);
        userInfo.setStatus(Constants.UserStatus.UNLOCKED.code);
        if (userInfoMapper.selectCount(userInfo) == 0) {
            return false;
        }
        return true;
    }

    private boolean existHrNo(String hrNo) {
        UserInfo userInfo = new UserInfo();
        userInfo.setHrNo(hrNo);
        userInfo.setStatus(Constants.UserStatus.UNLOCKED.code);
        if (userInfoMapper.selectCount(userInfo) == 0) {
            return false;
        }
        return true;
    }
}
