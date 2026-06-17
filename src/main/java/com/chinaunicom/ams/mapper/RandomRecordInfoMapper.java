package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.RandomRecordInfo;
import com.chinaunicom.ams.model.RandomRecordModel;
import com.chinaunicom.ams.model.UserModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface RandomRecordInfoMapper extends BaseMapper<RandomRecordInfo> {

    /**
     * 查询抽查打卡信息
     */
    List<RandomRecordModel> selectByCondition(@Param("randomRecordInfo")RandomRecordInfo randomRecordInfo);

    /**
     * 抽查打卡
     */
    int updateRandomStatus(@Param("randomRecordInfo")RandomRecordInfo randomRecordInfo);

    /**
     * 随机考勤统计
     */
    List<RandomRecordModel> randomStatistics(@Param("random") UserModel usermodel,@Param("groupId")Long groupId);
}