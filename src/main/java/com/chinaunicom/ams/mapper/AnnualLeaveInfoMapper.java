package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.AnnualLeaveInfo;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.model.AnnualLeaveModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface AnnualLeaveInfoMapper extends BaseMapper<AnnualLeaveInfo> {

    /**
     * 查询年假信息
     *
     * @param user
     * @return
     */
    AnnualLeaveInfo selectByUserIdAndYear(@Param("user") AnnualLeaveInfo user,@Param("groupId")Long groupId);

    /**
     * 批量导入年假信息
     *
     * @param list
     * @return
     */
    int insertBatch(@Param("list") List<AnnualLeaveInfo> list);

    /**
     * 更新年假使用情况
     *
     * @param annual
     * @return
     */
    int updateAnnualUsedCount(@Param("annual")AnnualLeaveInfo annual);

    /**
     * 查询年假信息
     *
     * @param annual
     * @return
     */
    IPageInfo<AnnualLeaveModel> selectByCondition(@Param("annual")AnnualLeaveModel annual);

    /**
     * 验证是否已存在年假信息
     *
     * @param userId
     * @param year
     * @return
     */
    Long checkByUserIdAndYear(@Param("userId")Long userId,@Param("year")String year);
}