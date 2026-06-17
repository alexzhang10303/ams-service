package com.chinaunicom.ams.common.page;

import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.factory.ObjectFactory;
import org.apache.ibatis.reflection.property.PropertyTokenizer;
import org.apache.ibatis.reflection.wrapper.ObjectWrapper;

import java.util.List;

/**
 * 自定义返回类型的PageObjectWrapper
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-09 下午 3:06
 * @version: 1.0.0
 */
public class PageObjectWrapper implements ObjectWrapper {

    private IPageInfo iPageInfo;

    @SuppressWarnings("rawtypes")
    public PageObjectWrapper(IPageInfo wrapped) {
        this.iPageInfo = wrapped;
    }

    @Override
    public Object get(PropertyTokenizer propertyTokenizer) {
        return null;
    }

    @Override
    public void set(PropertyTokenizer propertyTokenizer, Object o) {

    }

    @Override
    public String findProperty(String s, boolean b) {
        return null;
    }

    @Override
    public String[] getGetterNames() {
        return new String[0];
    }

    @Override
    public String[] getSetterNames() {
        return new String[0];
    }

    @Override
    public Class<?> getSetterType(String s) {
        return null;
    }

    @Override
    public Class<?> getGetterType(String s) {
        return null;
    }

    @Override
    public boolean hasSetter(String s) {
        return false;
    }

    @Override
    public boolean hasGetter(String s) {
        return false;
    }

    @Override
    public MetaObject instantiatePropertyValue(String s, PropertyTokenizer propertyTokenizer, ObjectFactory objectFactory) {
        return null;
    }

    @Override
    public boolean isCollection() {
        return false;
    }

    @Override
    public void add(Object o) {

    }

    @Override
    public <E> void addAll(List<E> list) {
        com.github.pagehelper.Page page = (com.github.pagehelper.Page) list;
        iPageInfo.setPageNum(page.getPageNum());
        iPageInfo.setPageSize(page.getPageSize());
        iPageInfo.setPages(page.getPages());
        iPageInfo.setList(page);
        iPageInfo.setSize(page.size());
        iPageInfo.setTotal(page.getTotal());
        if (page.size() == 0) {
            iPageInfo.setStartRow(0);
            iPageInfo.setEndRow(0);
        } else {
            iPageInfo.setStartRow(page.getStartRow() + 1);
            iPageInfo.setEndRow(iPageInfo.getStartRow() - 1 + iPageInfo.getSize());
        }
        iPageInfo.setNavigatePages(8);
        calcNavigatepageNums(iPageInfo, page);
        calcPage(iPageInfo);
        judgePageBoudary(iPageInfo);
    }

    @SuppressWarnings("rawtypes")
    private void calcNavigatepageNums(IPageInfo iPageInfo, com.github.pagehelper.Page page) {
        int pages = iPageInfo.getPages();
        int navigatePages = iPageInfo.getNavigatePages();
        int pageNum = iPageInfo.getPageNum();
        int[] navigatepageNums = null;
        if (pages <= navigatePages) {
            navigatepageNums = new int[pages];
            for (int i = 0; i < pages; i++) {
                navigatepageNums[i] = i + 1;
            }
        } else {
            navigatepageNums = new int[navigatePages];
            int startNum = pageNum - navigatePages / 2;
            int endNum = pageNum + navigatePages / 2;

            if (startNum < 1) {
                startNum = 1;
                for (int i = 0; i < navigatePages; i++) {
                    navigatepageNums[i] = startNum++;
                }
            } else if (endNum > pages) {
                endNum = pages;
                for (int i = navigatePages - 1; i >= 0; i--) {
                    navigatepageNums[i] = endNum--;
                }
            } else {
                for (int i = 0; i < navigatePages; i++) {
                    navigatepageNums[i] = startNum++;
                }
            }
        }
        iPageInfo.setNavigatepageNums(navigatepageNums);
    }

    @SuppressWarnings("rawtypes")
    private void calcPage(IPageInfo iPageInfo) {
        int[] navigatepageNums = iPageInfo.getNavigatepageNums();
        int pageNum = iPageInfo.getPageNum();
        if (navigatepageNums != null && navigatepageNums.length > 0) {
            if (pageNum > 1) {
                iPageInfo.setPrePage(pageNum - 1);
            }
            if (pageNum < iPageInfo.getPages()) {
                iPageInfo.setNextPage(pageNum + 1);
            }
        }
    }

    @SuppressWarnings("rawtypes")
    private void judgePageBoudary(IPageInfo iPageInfo) {
        int pageNum = iPageInfo.getPageNum();
        int pages = iPageInfo.getPages();
        iPageInfo.setIsFirstPage(pageNum == 1);
        iPageInfo.setIsLastPage(pageNum == pages);
        iPageInfo.setHasPreviousPage(pageNum > 1);
        iPageInfo.setHasNextPage(pageNum < pages);
    }
}
