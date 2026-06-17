package com.chinaunicom.ams.service.impl;

import cn.afterturn.easypoi.excel.entity.result.ExcelImportResult;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.poi.ValidationUtil;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.EncodeUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.ImportUserModel;
import com.chinaunicom.ams.model.UserModel;
import com.chinaunicom.ams.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserInfoMapper userInfoMapper;
    @Override
    public ComResult login(UserDto userDto) {

        ComResult<Object> result = ComResult.builder().success(true).message("登录成功!").build();
        UserInfo user = new UserInfo();
        user.setUserNo(userDto.getUserNo());

        List<UserInfo> userInfos = userInfoMapper.select(user);

        if (null == userInfos || userInfos.isEmpty()) {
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
//        map.put("userOption", dataService.selectUserOptions(loginUser.getId()));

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
        data.put("currentUser", userModels.get(0));
//        data.put("userOption", dataService.selectUserOptions(userModels.get(0).getId()));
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
        user.setUserNo(userDto.getUserNo());
        user.setGroupId(userDto.getGroupId());
        user.setHrLevel(userDto.getHrLevel());
        user.setHrNo(userDto.getHrNo());
        user.setIdCard(userDto.getIdCard());
        user.setPage(userDto.getCurrent());
        user.setPageSize(userDto.getPageSize());
        result.setData(userInfoMapper.selectByCondition(user));
        return result;
    }

    @Override
    public ComResult createUser(UserDto userDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        //验证是否存在userNo
        if(!existUserNo(userDto.getUserNo())){
            {
                result.setSuccess(false);
                result.setCode(ResultCode.exist_user_no.code);
                result.setMessage(ResultCode.exist_user_no.message);
                return result;
            }
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setHrNo(userDto.getHrNo());
        userInfo.setHrLevel(userDto.getHrLevel());
        userInfo.setUserNo(userDto.getUserNo());
        userInfo.setUserName(userDto.getUserName());
        userInfo.setAge(userDto.getAge());
        userInfo.setSex(userDto.getSex());
        userInfo.setGroupId(userDto.getGroupId());
        userInfo.setIdCard(userDto.getIdCard());
        userInfo.setPhone(userDto.getPhone());
        userInfo.setPassword(userDto.getPassword());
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
        userInfo.setUserNo(userDto.getUserNo());
        userInfo.setUserName(userDto.getUserName());
        userInfo.setAge(userDto.getAge());
        userInfo.setSex(userDto.getSex());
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
//                    Long id = giftInfoMapper.selectSeq();
//
//                    GiftInfo giftInfo = new GiftInfo();
//                    giftInfo.setId(id);
//                    giftInfo.setGiftNo("SP" + StringUtils.addStringToLength(id.toString(), "0", 8, -1));
//                    giftInfo.setGiftName(gift.getGiftName());
//                    giftInfo.setSpecs(gift.getSpecs());
//                    giftInfo.setPrice(new BigDecimal(gift.getPrice()));
//                    giftInfo.setGroupId(JwtTokenUtil.getGlobalGroupId());
//                    giftInfo.setSpecsCount(Long.parseLong(gift.getSpecsCount()));
//                    giftInfo.setQty(Long.parseLong(gift.getQty()));
//                    giftInfo.setStock(giftInfo.getSpecsCount() * giftInfo.getQty());
//                    giftInfo.setInTransit(0L);
//                    giftInfo.setStatus(Constants.GiftStatus.IN_STOCK.code);
//                    giftInfo.setInDate(DateUtil.formatStringToLocalDateTime(gift.getInDate() + " 00:00:00", DatetimePattern.CHINA_FORMAT_DATETIME1));
//                    giftInfo.setExpiryDate(DateUtil.formatStringToLocalDateTime(gift.getExpiryDate() + " 00:00:00", DatetimePattern.CHINA_FORMAT_DATETIME1));
//                    giftInfo.setSource(Constants.GiftSource.PURCHASE.desc);//导入的仅可为“自购”
//                    giftInfo.setSupplier(gift.getSupplier());
//                    giftInfo.setCreatedBy(JwtTokenUtil.getGlobalUserId());
//                    giftInfo.setCreatedTime(LocalDateTime.now());
//
//                    list.add(giftInfo);
                }
                int count = userInfoMapper.insertBatch(list);
                if (count <= 0) {
                    resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message(ResultCode.create_batch_user_failed.message);
                } else {
                    resultBuilder.data(count);
                }
            }
        } catch (Exception e) {
            resultBuilder.success(false).code(ResultCode.create_batch_user_failed.code).message(ResultCode.create_batch_user_failed.message);
        }

        return resultBuilder.build();
    }

    private boolean existUserNo(String userNo) {
        UserInfo userInfo = new UserInfo();
        userInfo.setUserNo(userNo);
        if (userInfoMapper.selectCount(userInfo) == 0) {
            return true;
        }
        return false;
    }
}
