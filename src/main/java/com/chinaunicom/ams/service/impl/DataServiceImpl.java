package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.dto.OptionDto;
import com.chinaunicom.ams.dto.RoleDto;
import com.chinaunicom.ams.dto.UserRoleDto;
import com.chinaunicom.ams.entity.OptionInfo;
import com.chinaunicom.ams.entity.Role;
import com.chinaunicom.ams.entity.RoleOptionRelation;
import com.chinaunicom.ams.entity.UserRoleRelation;
import com.chinaunicom.ams.mapper.*;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DataServiceImpl implements DataService {

    @Autowired
    private GroupInfoMapper groupInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private OptionInfoMapper optionInfoMapper;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private UserRoleRelationMapper userRoleRelationMapper;

    @Autowired
    private RoleOptionRelationMapper roleOptionRelationMapper;

    @Override
    public ComResult removeOption(OptionDto optionDto) {
        optionInfoMapper.deleteByPrimaryKey(optionDto.getId());
        return ComResult.builder().success(true).message("删除成功!").build();
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult addOption(OptionDto optionDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");
        OptionInfo optionInfo = new OptionInfo();
        optionInfo.setCode(optionDto.getCode());
        optionInfo.setComponent(optionDto.getComponent());
        optionInfo.setDetail(optionDto.getDetail());
        optionInfo.setHide(optionDto.isHide() ? 1 : 0);
        optionInfo.setLevelStep(optionDto.getLevelStep());
        optionInfo.setParentLevelId(optionDto.getParentLevelId());
        optionInfo.setUrl(optionDto.getUrl());
        optionInfo.setIcon(optionDto.getIcon());
        optionInfo.setCode(optionDto.getCode());
        if (optionInfoMapper.insertSelective(optionInfo) <= 0) {
            resultBuilder.success(false).code(ResultCode.save_option_failed.code).message(ResultCode.save_option_failed.message);
        }
        return resultBuilder.build();
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult editOption(OptionDto optionDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");

        OptionInfo oldOption = optionInfoMapper.selectByPrimaryKey(optionDto.getId());
        oldOption.setComponent(optionDto.getComponent());
        oldOption.setCode(optionDto.getCode());
        oldOption.setHide(optionDto.isHide() ? 1 : 0);
        oldOption.setDetail(optionDto.getDetail());
        oldOption.setLevelStep(optionDto.getLevelStep());
        oldOption.setParentLevelId(optionDto.getParentLevelId());
        oldOption.setUrl(optionDto.getUrl());
        oldOption.setIcon(optionDto.getIcon());
        if (optionInfoMapper.updateByPrimaryKeySelective(oldOption) <= 0) {
            resultBuilder.success(false).code(ResultCode.save_option_failed.code).message(ResultCode.save_option_failed.message);
        }
        return resultBuilder.build();
    }

    @Override
    public ComResult queryOptionList() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<OptionModel> optionList = optionInfoMapper.queryOptionList();
        List<OptionModel> rootOptionList =
                optionList.stream().filter(o -> null == o.getParentId() || o.getParentId() == 0).map(
                        m -> {
                            m.recursiveChildren(optionList);
                            return m;
                        }
                ).collect(Collectors.toList());

        result.setData(rootOptionList);
        return result;
    }

    @Override
    public ComResult queryRoleList(RoleDto roleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("查询成功!");
        RoleModel roleModel = new RoleModel();
        roleModel.setPage(roleDto.getCurrent());
        roleModel.setPageSize(roleDto.getPageSize());

        IPageInfo<RoleModel> pageInfo = roleMapper.queryRoleList(roleModel);
        if (null != pageInfo && null != pageInfo.getList() && !pageInfo.getList().isEmpty()) {
            for (RoleModel role : pageInfo.getList()) {
                List<OptionRoleAssignedModel> optionAssignedList = roleOptionRelationMapper.queryOptionAssignedList(role.getId());
                if (null != optionAssignedList && !optionAssignedList.isEmpty()) {
                    String optionNames = optionAssignedList.stream().map(x -> x.getName()).collect(Collectors.joining("、"));
                    role.setOptionName(optionNames);
                }
            }
        }
        return resultBuilder.data(pageInfo).build();
    }

    @Override
    @Transactional
    public ComResult assignOption(RoleDto roleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");

        List<OptionDto> optionDtos = Optional.ofNullable(roleDto.getOptionList()).orElse(new ArrayList<>());
        List<RoleOptionRelation> roleOptionRelations = new ArrayList<>();
        Set<Long> optionIdSet = new HashSet<>();
        for (OptionDto optionDto : optionDtos) {
            if (!optionIdSet.contains(optionDto.getId())) {
                RoleOptionRelation roleOptionRelation = new RoleOptionRelation();
                roleOptionRelation.setOptionId(optionDto.getId());
                roleOptionRelation.setRoleId(roleDto.getId());
                roleOptionRelations.add(roleOptionRelation);
            }
        }
        roleOptionRelationMapper.deleteByRoleId(roleDto.getId());
        if (!roleOptionRelations.isEmpty()) {
            roleOptionRelationMapper.insertBatch(roleOptionRelations);
        }
        return resultBuilder.build();
    }

    @Override
    public List<LoginOptionModel> selectUserOptions(Integer userId) {
        // 1.获取用户分配的权限
        List<LoginOptionModel> userAssignedOptions = roleOptionRelationMapper.selectUserOptions(userId);
        List<LoginOptionModel> authorizedOptions = new ArrayList<>();

        if (!CollectionUtils.isEmpty(userAssignedOptions)) {
            Set<Integer> idSet = new HashSet<>();
            // 2. 递归获取父级的菜单/子菜单
            for (LoginOptionModel userAssignedOption : userAssignedOptions) {
                if (!idSet.contains(userAssignedOption.getId())) {
                    idSet.add(userAssignedOption.getId());
                    authorizedOptions.add(userAssignedOption);
                }
                // 递归获取父菜单
                findParentRecursive(idSet, authorizedOptions, userAssignedOption);
                // 递归获取子菜单
                findChildrenRecursive(idSet, authorizedOptions, userAssignedOption);
            }
        }

        List<LoginOptionModel> rootOtionAssignedList =
                authorizedOptions.stream().filter(o -> null == o.getParentId() || o.getParentId() == 0).map(
                        m -> {
                            m.recursiveAssigneChildren(authorizedOptions);
                            return m;
                        }
                ).collect(Collectors.toList());
        return rootOtionAssignedList;
    }

    private void findChildrenRecursive(Set<Integer> idSet, List<LoginOptionModel> authorizedOptions, LoginOptionModel userAssignedOption) {
        List<LoginOptionModel> childrenOptions = roleOptionRelationMapper.selectOptionsByPId(userAssignedOption.getId());
        if (!CollectionUtils.isEmpty(childrenOptions)) {
            for (LoginOptionModel childrenOption : childrenOptions) {
                if (!idSet.contains(childrenOption.getId())) {
                    idSet.add(childrenOption.getId());
                    authorizedOptions.add(childrenOption);
                }
                findChildrenRecursive(idSet, authorizedOptions, childrenOption);
            }
        }
    }

    private void findParentRecursive(Set<Integer> idSet, List<LoginOptionModel> authorizedOptions, LoginOptionModel userAssignedOption) {
        if (null != userAssignedOption && null != userAssignedOption.getParentId() && userAssignedOption.getParentId() != 0) {
            LoginOptionModel parentOption = roleOptionRelationMapper.selectOptionById(userAssignedOption.getParentId());
            if (!idSet.contains(userAssignedOption.getParentId())) {
                idSet.add(parentOption.getId());
                authorizedOptions.add(parentOption);
            }
            // 递归获取父菜单
            findParentRecursive(idSet, authorizedOptions, parentOption);
        }
    }

    @Override
    public ComResult queryOptionAssignedList(RoleDto roleDto) {
        List<OptionRoleAssignedModel> optionAssignedList = roleOptionRelationMapper.queryOptionAssignedList(roleDto.getId());
        Set<Integer> ids = new HashSet<>();
        List<OptionRoleAssignedModel> resultOptions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(optionAssignedList)) {
            for (OptionRoleAssignedModel assignedModel : optionAssignedList) {
                if (!ids.contains(assignedModel.getId())) {
                    ids.add(assignedModel.getId());
                    resultOptions.add(assignedModel);
                }
                // 递归获取父菜单
                findParentRecursive(ids, resultOptions, assignedModel);
            }
        }

        List<OptionRoleAssignedModel> rootOtionAssignedList =
                resultOptions.stream().filter(o -> null == o.getParentId() || o.getParentId() == 0).map(
                        m -> {
                            m.recursiveAssigneChildren(resultOptions);
                            return m;
                        }
                ).collect(Collectors.toList());

        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!")
                .data(rootOtionAssignedList).build();
        return result;
    }


    private void findParentRecursive(Set<Integer> idSet, List<OptionRoleAssignedModel> assignedModels, OptionRoleAssignedModel assignedModel) {
        if (null != assignedModel && null != assignedModel.getParentId() && assignedModel.getParentId() != 0) {
            OptionInfo optionInfo = optionInfoMapper.selectByPrimaryKey(assignedModel.getParentId());
            OptionRoleAssignedModel parentOption = new OptionRoleAssignedModel();
            parentOption.setChecked(false);
            parentOption.setId(optionInfo.getId());
            parentOption.setName(optionInfo.getDetail());
            parentOption.setParentId(optionInfo.getParentLevelId());

            if (!idSet.contains(assignedModel.getParentId())) {
                idSet.add(parentOption.getId());
                assignedModels.add(parentOption);
            }
            // 递归获取父菜单
            findParentRecursive(idSet, assignedModels, parentOption);
        }
    }

    @Override
    public ComResult queryRoleOptionList(RoleDto roleDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<RoleOptionRelation> list = roleOptionRelationMapper.selectOptionByRoleId(roleDto.getId());
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (RoleOptionRelation optionRelation : list) {
            if (map.containsKey(optionRelation.getRoleId())) {
                for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                    if (entry.getKey().equals(optionRelation.getRoleId())) {
                        entry.getValue().add(optionRelation.getOptionId());
                    }
                }
            } else {
                List<Integer> optionList = new ArrayList<>();
                optionList.add(optionRelation.getOptionId());
                map.put(optionRelation.getRoleId(), optionList);
            }
        }

        List<RoleOptionModel> optionModelList = new ArrayList<>();
        if (map.size() > 0) {
            for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                RoleOptionModel model = new RoleOptionModel();
                model.setRoleId(entry.getKey());
                model.setOptionIdList(entry.getValue());
                optionModelList.add(model);
            }
        }

        result.setData(optionModelList);
        return result;
    }


    @Override
    public ComResult addRole(RoleDto roleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");
        Role role = new Role();
        role.setRoleName(roleDto.getName());

        if (roleMapper.selectCount(role) > 0) {
            resultBuilder.success(false).code(ResultCode.exist_role.code).message(ResultCode.exist_role.message);
        } else {
            if (roleMapper.insertSelective(role) <= 0) {
                resultBuilder.success(false).code(ResultCode.save_role_failed.code).message(ResultCode.save_role_failed.message);
            }
        }
        return resultBuilder.build();
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public ComResult editRole(RoleDto roleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");

        if (roleHasAssigned(roleDto.getId())) {
            resultBuilder.success(false).code(ResultCode.used_role.code).message(ResultCode.used_role.message);
        } else {
            Role oldRole = new Role();
            oldRole.setRoleName(roleDto.getName());

            oldRole = roleMapper.selectOne(oldRole);
            if (oldRole != null && !oldRole.getId().equals(roleDto.getId())) {
                resultBuilder.success(false).code(ResultCode.exist_role.code).message(ResultCode.exist_role.message);
            } else {
                if (null == oldRole) {
                    oldRole = roleMapper.selectByPrimaryKey(roleDto.getId());
                }
                oldRole.setRoleName(roleDto.getName());
                if (roleMapper.updateByPrimaryKeySelective(oldRole) <= 0) {
                    resultBuilder.success(false).code(ResultCode.save_role_failed.code).message(ResultCode.save_role_failed.message);
                }
            }
        }
        return resultBuilder.build();

    }

    @Override
    public ComResult RemoveRole(RoleDto roleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("删除成功!");
        if (roleHasAssigned(roleDto.getId())) {
            resultBuilder.success(false).code(ResultCode.used_role.code).message(ResultCode.used_role.message);
        } else {
            roleOptionRelationMapper.deleteByRoleId(roleDto.getId());
            roleMapper.deleteByPrimaryKey(roleDto.getId());
        }
        return resultBuilder.build();
    }


    @Override
    public ComResult assignRole(UserRoleDto userRoleDto) {
        ComResult.ComResultBuilder<Object> resultBuilder = ComResult.builder().success(true).message("保存成功!");

        List<UserRoleDto.UserRoleRoleIds> userRoleRoleIds = Optional.ofNullable(userRoleDto.getRoleIds()).orElse(new ArrayList<>());
        List<UserRoleRelation> userRoleRelations = new ArrayList<>();
        Set<Integer> optionIdSet = new HashSet<>();
        for (UserRoleDto.UserRoleRoleIds userRoleRoleId : userRoleRoleIds) {
            UserRoleRelation userRoleRelation = new UserRoleRelation();
            userRoleRelation.setUserId(userRoleDto.getUserId());
            userRoleRelation.setRoleId(userRoleRoleId.getRoleId());
            userRoleRelations.add(userRoleRelation);
        }
        userRoleRelationMapper.deleteByUserId(userRoleDto.getUserId());
        if (!userRoleRelations.isEmpty()) {
            userRoleRelationMapper.insertBatch(userRoleRelations);
        }
        return resultBuilder.build();
    }

    @Override
    public List<Role> selectUserRoles(Integer userId) {
        return userRoleRelationMapper.selectUserRoles(userId);
    }

    /**
     * 判断角色是否已经分配
     *
     * @param roleId
     * @return
     */
    private boolean roleHasAssigned(Integer roleId) {
        UserRoleRelation userRoleRelation = new UserRoleRelation();
        userRoleRelation.setRoleId(roleId);
        return userRoleRelationMapper.selectCount(userRoleRelation) > 0;
    }
}
