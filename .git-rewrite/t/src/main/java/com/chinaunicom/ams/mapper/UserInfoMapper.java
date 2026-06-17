package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.UserInfo;
import com.chinaunicom.ams.model.UserModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface UserInfoMapper extends BaseMapper<UserInfo> {
    IPageInfo<UserModel> selectByCondition(@Param("user") UserModel user);

    List<UserModel> queryLoginInfoByUserId(@Param("userId") Long userId);

    /**
     * 批量插入商品
     *
     * @param list
     * @return
     */
    int insertBatch(@Param("list") List<UserInfo> list);
}