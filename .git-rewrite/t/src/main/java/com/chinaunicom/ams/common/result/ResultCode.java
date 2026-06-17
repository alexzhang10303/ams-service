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
    create_failed(2000,"创建失败！"),
    reset_pwd_failed(2001, "重置密码失败!"),
    edit_failed(2002, "保存编辑失败!"),
    unlock_failed(2003, "解锁失败!"),
    lock_failed(2004, "锁定失败!"),
    exist_user_no(2005, "用户账号已存在!"),
    edit_pwd_failed(2006, "修改密码失败!"),
    error_pwd_failed(2007, "原密码错误!"),
    error_init_pwd_failed(2008, "新密码不可与初始密码相同!"),
    create_batch_user_failed(2009,"批量新增失败！"),
    create_gift_failed(3000,"商品创建失败！"),
    create_batch_gift_failed(3001,"批量新增失败！"),
    edit_gift_failed(3002,"编辑保存失败！"),
    sign_gift_failed(3003,"商品签收失败！"),
    allot_gift_failed(3004,"调配失败！"),
    allot_group_failed(3005,"调出调入机构不能是同一机构，无法进行当前操作！"),
    no_sign_gift_failed(3006,"当前在途商品不支持直接签收（包含申领在途商品）！"),
    gift_stock_failed(3007,"调出方库存不足！"),
    create_promotion_failed(4000,"活动创建失败！"),
    create_black_list_rule_failed(4001,"黑名单规则创建失败！"),
    create_promotion_gift_failed(4002,"活动礼品明细创建失败！"),
    create_promotion_rule_failed(4003,"活动规则明细创建失败！"),
    edit_promotion_failed(4004,"活动编辑失败！"),
    delete_promotion_gift_failed(4005,"移除礼品失败！该礼品已有领取记录！"),
    delete_promotion_gift_stock_failed(4006,"移除礼品失败！"),
    delete_promotion_rule_failed(4007,"移除规则失败！"),
    import_white_list_failed(4008,"白名单导入失败！"),
    no_promotion_rule_failed(4009,"暂不支持该业务规则创建！"),
    delete_promotion_content_failed(4010,"移除活动内容失败！已有礼品领用记录!"),
    delete_content_failed(4011,"移除活动内容失败！"),
    close_promotion_failed(4012,"活动关闭失败！"),
    add_gift_is_exist_failed(4013,"该礼品已配置，请合并处理！"),
    black_list_edit_failed(4014,"黑名单规则编辑失败！"),
    edit_product_failed(4015,"活动支持存款产品编辑失败！"),
    create_application_info_failed(5000,"申领失败！"),
    query_promotion_gift_failed(5001,"当前活动未配置礼品清单，无法申领！"),
    application_gift_failed(5002,"调配失败！"),
    no_need_application_failed(5003,"当前所在机构无需申领该礼品！"),
    application_refuse_failed(5004,"审批失败！"),
    gift_application_failed(5005,"礼品申领总数不可为0！"),
    stock_count_failed(5006,"调配失败,可用库存不足！"),
    gift_deploy_failed(5007,"礼品调配总数不可为0！"),
    check_rule_failed(6000,"发放验证失败！无可用规则！"),
    commit_convert_failed(6001,"发放提交失败！"),
    commit_receive_failed(6002,"领用提交失败！"),
    edit_customer_failed(6003,"编辑用户信息失败！"),
    delete_customer_failed(6004,"删除用户信息失败！"),
    batch_supplement_failed(6005,"批量补录提交失败！"),
    check_customer_failed(6006,"验证不通过，暂无领用礼品资格！"),
    no_check_failed(6007,"无需验证！"),
    receive_out_of_total_failed(6008,"领用提交失败！领用数量已超出活动可用总数！"),
    receive_out_of_stock_failed(6009,"领用提交失败！领用数量已超出可用库存数！"),
    not_in_white_list_failed(6010,"用户不可参与当前活动！"),
    in_black_list_failed(6011,"当前用户已触发黑名单预警条件！"),
    receive_count_failed(6012,"领用总数不可为0！"),
    receive_out_of_limit_failed(6013,"领用提交失败！领用数量已超出该礼品兑换上限！"),
    check_luck_failed(6014,"很遗憾，没有中奖！"),
    convert_failed(6015,"已超出可兑积分范围！"),
    unknown_report_type_failed(7000,"未知类型报表！"),
    report_date_is_null_failed(7001,"查询日期不能为空！"),
    report_date_too_long_failed(7002,"查询日期范围不能超过7天！"),
    edit_groupInfo_failed(8000,"编辑组织信息失败！"),
    add_groupInfo_failed(8001,"新增组织信息失败！"),
    exist_option_code(9001,"菜单代码已经存在！"),
    save_option_failed(9002,"保存菜单信息失败！"),
    exist_user_type(9003,"角色已存在！"),
    save_user_type_failed(9004,"保存角色信息失败！"),
    used_user_type(9005,"已有用户分配该角色！"),
    ;

    public int code;
    public String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
