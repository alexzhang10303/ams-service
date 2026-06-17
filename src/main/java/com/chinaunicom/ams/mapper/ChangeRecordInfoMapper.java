package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.ChangeRecordInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface ChangeRecordInfoMapper extends BaseMapper<ChangeRecordInfo> {


    /**
     * 查询请假单关联的调班信息
     *
     * @param leaveRecordId
     * @return
     */
    List<ChangeRecordInfo> selectByLeaveRecordId(@Param("leaveRecordId")Long leaveRecordId);

    /**
     * 更新调班单对应的原排班信息
     *
     * @param changeId
     * @return
     */
    int updateOldAttendanceById(@Param("changeId")Long changeId);

    /**
     * 更新调班单状态
     *
     * @param change
     * @return
     */
    int updateStatusByLeaveId(@Param("change")ChangeRecordInfo change);


}