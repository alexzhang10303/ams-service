package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.entity.AppLoginInfo;
import com.chinaunicom.ams.entity.UserInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;
@Repository
public interface AppLoginInfoMapper extends BaseMapper<AppLoginInfo> {

    /**
     * 查询是否有用户的排班信息
     *
     * @param userId
     * @return
     */
    Long selectCountByUserId(@Param("userId")Long userId);

    /**
     * 更新用戶设备信息
     *
     * @param user
     * @return
     */
    int updateDeviceNoByUserId(@Param("user") AppLoginInfo user);

    /**
     * 更新用戶推送ID
     *
     * @param user
     * @return
     */
    int updateMsgIDByUserId(@Param("user") AppLoginInfo user);

    /**
     * 更新App登录信息
     *
     * @param userId
     * @return
     */
    AppLoginInfo selectByUserId(@Param("userId")Long userId);

    /**
     * 查询App登录信息
     *
     * @param loginNo
     * @return
     */
    AppLoginInfo selectByLoginNo(@Param("loginNo")String loginNo);

    /**
     * 根据用户ID查询人脸信息
     *
     * @param userId
     * @return
     */
    String selectImageByUserId(@Param("userId")Long userId);

    /**
     * 校验验证码
     *
     * @param loginNo
     * @param captcha
     * @return
     */
    int checkCAPTCHA(@Param("loginNo")String loginNo,@Param("captcha")String captcha);

    /**
     * 根据用户ID查询清空token
     *
     * @param userId
     * @return
     */
    int updateTokenByUserId(@Param("userId")Long userId);

    /**
     * 更新用戶设备信息
     *
     * @param captcha
     * @param loginNo
     * @param minStep
     * @return
     */
    int updateCaptchaByLoginNo(@Param("captcha")String captcha,@Param("minStep")Long minStep,@Param("loginNo")String loginNo);
}