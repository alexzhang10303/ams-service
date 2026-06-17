package com.chinaunicom.ams.common.page;

import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.ReflectionException;
import org.apache.ibatis.reflection.wrapper.DefaultObjectWrapperFactory;
import org.apache.ibatis.reflection.wrapper.ObjectWrapper;

/**
 * 自定义的PageObjectWrapperFactory
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-09 下午 3:13
 * @version: 1.0.0
 */
public class PageObjectWrapperFactory extends DefaultObjectWrapperFactory {

    @Override
    public boolean hasWrapperFor(Object object) {
        if (object instanceof IPageInfo) {
            return true;
        }
        return false;
    }

    @SuppressWarnings("rawtypes")
    @Override
    public ObjectWrapper getWrapperFor(MetaObject metaObject, Object object) {
        if (object instanceof IPageInfo) {
            return new PageObjectWrapper((IPageInfo) object);
        }
        throw new ReflectionException("The DefaultObjectWrapperFactory should never be called to provide an ObjectWrapper.");
    }
}
