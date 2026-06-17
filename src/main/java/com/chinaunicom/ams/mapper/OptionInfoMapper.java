package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.OptionInfo;
import com.chinaunicom.ams.model.OptionModel;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface OptionInfoMapper extends BaseMapper<OptionInfo> {

    List<OptionModel> queryOptionList();

}