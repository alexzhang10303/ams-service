package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.UserDto;
import org.apache.catalina.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface UserService {
    /**
     * 删除用户
     *
     * @param userDto
     * @return
     */
    ComResult deleteUser(UserDto userDto);
    /**
     * 用户登录
     *
     * @param userDto
     * @return
     */
    ComResult login(UserDto userDto);

    /**
     * 根据JwtToken获取当前登陆用户
     *
     * @return
     */
    ComResult currentUser();
    /**
     * 用户查询
     *
     * @param userDto
     * @return
     */
    ComResult list(UserDto userDto);
    /**
     * 根据姓名查询用户
     *
     * @param userDto
     * @return
     */
    ComResult listUserByName(UserDto userDto);
    /**
     * 用户创建
     *
     * @param userDto
     * @return
     */
    ComResult createUser(UserDto userDto);

    /**
     * 用户重置密码
     *
     * @param userDto
     * @return
     */
    ComResult resetPassword(UserDto userDto);

    /**
     * 账号开启/关闭
     *
     * @param userDto
     * @return
     */
    ComResult changeStatus(UserDto userDto) throws Exception;

    /**
     * 用户信息编辑
     *
     * @param userDto
     * @return
     */
    ComResult editUser(UserDto userDto);

    /**
     * 修改密码
     *
     * @param userDto
     * @return
     */
    ComResult editPassword(UserDto userDto);

    /**
     * 批量导入用户
     * @param file
     * @return
     */
    ComResult importUser(MultipartFile file);

    /**
     * 修改保安所属机构
     * @param userDto
     * @return
     */
    ComResult editGroupId(UserDto userDto);

    /**
     * 查询个人驻点履历信息
     * @param userDto
     * @return
     */
    ComResult queryUserStationDetails(UserDto userDto);
    /**
     * 获取人事模板动态数据
     */
    Map<Integer, String[]> getUserBatchTemp();
}
