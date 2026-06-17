package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.GroupLevelInfo;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface GroupLevelInfoMapper extends BaseMapper<GroupLevelInfo> {

    /**
     * 查询组织层级名称信息
     *
     * @param
     * @return
     */
    List<String> selectLevelName();
}