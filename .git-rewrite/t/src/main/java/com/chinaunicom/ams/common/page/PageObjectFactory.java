package com.chinaunicom.ams.common.page;

import org.apache.ibatis.reflection.factory.DefaultObjectFactory;

/**
 * 自定义PageObjectFactory
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-09 下午 3:04
 * @version: 1.0.0
 */
public class PageObjectFactory extends DefaultObjectFactory {

    private static final long serialVersionUID = 3963031299778136554L;
    /**
     * 如果类型为page的话让其也判断为集合
     */
    public <T> boolean isCollection(Class<T> type) {
        if (type == IPageInfo.class) {
            return true;
        }
        return super.isCollection(type);
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T create(Class<T> type) {
        if (type == IPageInfo.class) {
            return (T) new IPageInfo();
        }
        return create(type, null, null);
    }
}
