package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.AppVersionInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

@Repository
public interface AppVersionInfoMapper extends BaseMapper<AppVersionInfo> {

    AppVersionInfo queryNewBuild(@Param("osType")Long osType);

}