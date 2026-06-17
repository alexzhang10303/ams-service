package com.chinaunicom.ams.common.result;

/**
 * 返回码定义
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-12 上午 9:36
 * @version: 1.0.0
 */
public enum ResultCode {

    system_error(-1, "系统异常!"),
    login_failed(1000, "登录失败, 请重试!"),
    invalid_user_no(1001, "无效的账号!"),
    invalid_password(1002, "无效的密码!"),
    not_login(1003, "用户未登录, 请先登录!"),
    required_miss(1004, "缺少必填参数!"),
    need_change_password(1005, "密码为初始密码，请及时修改!"),
    user_locked(1006, "用户已锁定!"),
    already_login(1007, "已在其他终端登录！"),
    first_login(1008, "初次登录App，请进行人脸识别认证！"),
    first_upload_failed(1009, "初次提交人脸失败"),
    delete_user_failed(1010, "用户删除失败"),
    user_used_failed(1011, "用户删除失败，该用户已存在使用信息"),
    msg_id_update_failed(1012, "更新推送ID失败, 请重试!"),
    version_check_failed_un_compel(1013, "发现新版本，请更新到最新版本。"),
    version_check_failed_compel(1013, "当前版本过低，请更新到最新版本。"),
    version_check_failed_error_os(1013, "当前版本不适合您手机，请更新到最新版本。"),
    version_update_failed(1014, "当前版本登录版本号更新失败"),

    create_failed(2000, "创建失败！"),
    reset_pwd_failed(2001, "重置密码失败!"),
    edit_failed(2002, "保存编辑失败!"),
    unlock_failed(2003, "解锁失败!"),
    lock_failed(2004, "锁定失败!"),
    exist_user_no(2005, "用户账号已存在!"),
    edit_pwd_failed(2006, "修改密码失败!"),
    error_pwd_failed(2007, "原密码错误!"),
    error_init_pwd_failed(2008, "新密码不可与初始密码相同!"),
    create_batch_user_failed(2009, "批量新增失败！"),
    single_point_login(2010, "已在其他设备登录！"),
    code_expire(2011, "验证码过期！"),
    send_code_failed(2012, "验证码发送失败！"),
    update_code_failed(2013, "验证码保存失败！"),
    exist_id_card(2014, "身份证已存在!"),


    create_group_failed(3000, "组织新建失败！"),
    edit_group_failed(3001, "编辑组织信息失败！"),

    create_customer_failed(4000, "新建驻点失败！"),
    edit_customer_failed(4001, "编辑驻点信息失败！"),
    delete_customer_failed(4002, "删除驻点信息失败！"),

    create_station_failed(5000, "新建岗位失败！"),
    edit_station_failed(5001, "编辑岗位信息失败！"),
    delete_station_failed(5002, "删除岗位信息失败！"),
    delete_attendance_failed(5003, "移除排班信息失败！"),
    too_many_delete_failed(5004, "移除排班信息失败，总记录不可超过200条，请分批删除！"),

    create_team_failed(6000, "新建班组失败！"),
    edit_team_failed(6001, "编辑班组信息失败！"),
    delete_team_failed(6002, "删除班组信息失败！"),
    sch_team_failed(6003, "排班失败！"),
    shift_team_failed(6004, "调班失败！"),
    sch_confirm_failed(6005, "排班下发失败！"),
    create_batch_sche_failed(6006, "排班批量导入失败！"),
    create_batch_annual_failed(6007, "年假批量导入失败！"),
    attendance_confirm_failed(6008, "考勤下发失败！"),
    sch_confirm_msg_insert_failed(6009, "排班下发信息插入失败！"),
    attendance_confirm_msg_insert_failed(6010, "考勤下发信息插入失败！"),
    sch_confirm_list_failed(6011, "排班下发中存在已下发的记录，无法重复下发！"),
    used_team_failed(6012, "该班组已有排班记录，删除班组信息失败！"),
    used_station_failed(6013, "该岗位已有班组记录，删除岗位信息失败！"),
    too_max_confirm_failed(6014, "排班下发失败，总记录不可超过1000条，请分批下发！"),

    confirm_shift_failed(7001, "确认排班信息失败！"),
    chock_in_failed(7002, "打卡失败！"),
    realtime_location_failed(7003, "实时位置上传失败！"),
    leave_failed(7004, "请假提交失败！"),
    approval_failed(7005, "请假审批失败！"),
    change_failed(7006, "调班失败！"),
    notice_failed(7007, "通知信息失败！"),
    new_shift_add_failed(7008, "调班新增失败！"),
    check_failed(7009, "不是本人打卡！"),
    random_failed(7010, "随机考勤添加失败！"),
    radius_check_failed(7011, "打卡参数已修改，请重新登录！"),
    date_check_failed(7012, "打卡日期验证失败，请调整时间后重新打卡！"),
    cancel_failed(7013, "请假撤销失败！"),
    approval_check_failed(7014, "审批人信息验证失败！"),
    confirm_shift_msg_failed(7015, "确认排班消息更新失败！"),
    confirm_attendance_msg_failed(7016, "确认考勤消息更新失败！"),
    confirm_no_data_failed(7017, "未找到匹配的确认消息！"),
    random_msg_failed(7018, "随机考勤通知信息添加失败！"),
    random_timeout_failed(7019, "考勤抽检信息已过期！"),
    update_annual_failed(7020, "年假更新失败！"),
    random_msg_update_failed(7021, "考勤抽检信息更新失败！"),
    image_check_failed(7022, "未进行人脸识别初始化！"),
    update_status_failed(7023, "更新考勤状态失败！"),
    realtime_location_cancel(7024, "实时位置信息无效！"),
    leave_datetime_failed(7025, "请选择正确的日期范围！"),


    edit_system_failed(8001, "系统参数更新失败！"),
    edit_annual_failed(8002, "年假信息更新失败！"),
    batch_annual_failed(8003, "批量新增年假失败！"),

    exist_option_code(9001, "菜单代码已经存在！"),
    save_option_failed(9002, "保存菜单信息失败！"),
    exist_role(9003, "角色已存在！"),
    save_role_failed(9004, "保存角色信息失败！"),
    used_role(9005, "已有用户分配该角色！"),

    ;

    public int code;
    public String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
