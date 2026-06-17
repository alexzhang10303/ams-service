package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.GroupInfoDto;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.entity.GroupInfo;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.mapper.GroupInfoMapper;
import com.chinaunicom.ams.model.GroupInfoModel;
import com.chinaunicom.ams.service.GroupInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class GroupInfoServiceImpl implements GroupInfoService {
    @Autowired
    private GroupInfoMapper groupInfoMapper;

    @Override
    public ComResult addGroupInfo(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("创建成功!").build();
        //新建组织信息
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setGroupName(groupInfoDto.getGroupName());
        groupInfo.setGroupCode(groupInfoDto.getGroupCode());
        groupInfo.setGroupLevel(groupInfoDto.getGroupLevel());
        groupInfo.setUpperGroupId(groupInfoDto.getUpperGroupId());
        groupInfo.setIsNeedExamine(groupInfoDto.getIsNeedExamine());
        groupInfo.setExamineUserId(groupInfoDto.getExamineUserId());
        groupInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        groupInfo.setCreateDate(LocalDateTime.now());

        if (groupInfoMapper.insertSelective(groupInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.create_failed.code);
            result.setMessage(ResultCode.create_failed.message);
        }
        return result;
    }

    @Override
    public ComResult editGroup(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("修改成功!").build();
        GroupInfo groupInfo = groupInfoMapper.selectByPrimaryKey(groupInfoDto.getId());
        groupInfo.setGroupName(groupInfoDto.getGroupName());
        groupInfo.setGroupCode(groupInfoDto.getGroupCode());
        groupInfo.setGroupLevel(groupInfoDto.getGroupLevel());
        groupInfo.setUpperGroupId(groupInfoDto.getUpperGroupId());
        groupInfo.setIsNeedExamine(groupInfoDto.getIsNeedExamine());
        groupInfo.setExamineUserId(groupInfoDto.getExamineUserId());
        if (groupInfoMapper.updateByPrimaryKeySelective(groupInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.edit_group_failed.code);
            result.setMessage(ResultCode.edit_group_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryGroupInfoById(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        GroupInfo groupInfo = groupInfoMapper.selectByPrimaryKey(groupInfoDto.getId());
        result.setData(groupInfo);
        return result;
    }

    @Override
    public ComResult deleteGroup(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();
        groupInfoMapper.deleteByPrimaryKey(groupInfoDto.getId());
        return result;
    }

    @Override
    public ComResult listGroupInfo(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        GroupInfoModel model = new GroupInfoModel();
        model.setPage(groupInfoDto.getCurrent());
        model.setPageSize(groupInfoDto.getPageSize());
        model.setGroupLevel(groupInfoDto.getGroupLevel());
        model.setGroupName(groupInfoDto.getGroupName());
        model.setGroupCode(groupInfoDto.getGroupCode());
        result.setData(groupInfoMapper.listGroupInfo(model));
        return result;
    }

    /**
     * 根据组织名称查询组织信息
     *
     * @param groupInfoDto
     * @return
     */
    @Override
    public ComResult listGroupByName(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        GroupInfoModel model = new GroupInfoModel();
        model.setGroupLevel(groupInfoDto.getGroupLevel());
        model.setGroupName(groupInfoDto.getGroupName());
        result.setData(groupInfoMapper.selectGroupInfoByName(model));
        return result;
    }
}
