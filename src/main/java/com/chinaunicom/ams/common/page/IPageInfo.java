package com.chinaunicom.ams.common.page;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 自定义的PageInfo对象
 *
 * @param <T>
 */
public class IPageInfo<T> extends PageInfo<T> {

    public IPageInfo() {
        super();
    }

    public IPageInfo(Page page) {
        super(page);
    }

    /**
     * 每页大小
     *
     * @return
     */
    @Override
    @JsonIgnore
    //@JsonProperty(value = "page_row")
    public int getPageSize() {
        return super.getPageSize();
    }

    /**
     * 当前页
     *
     * @return
     */
    @Override
    @JsonIgnore
    //@JsonProperty(value = "current_page")
    public int getPageNum() {
        return super.getPageNum();
    }

    /**
     * 总页数
     *
     * @return
     */
    @Override
    @JsonIgnore
    //@JsonProperty(value = "total_page")
    public int getPages() {
        return super.getPages();
    }

    /**
     * 总记录数
     *
     * @return
     */
    @Override
    @JsonProperty(value = "total")
    public long getTotal() {
        return super.getTotal();
    }

    /**
     * 记录行
     *
     * @return
     */
    @Override
    @JsonProperty(value = "data")
    public List<T> getList() {
        return super.getList();
    }

    @Override
    @JsonIgnore
    public int getSize() {
        return super.getSize();
    }

    @Override
    @JsonIgnore
    public int getStartRow() {
        return super.getStartRow();
    }

    @Override
    @JsonIgnore
    public int getEndRow() {
        return super.getEndRow();
    }

    @Override
    @JsonIgnore
    public int getPrePage() {
        return super.getPrePage();
    }

    @Override
    @JsonIgnore
    public int getNextPage() {
        return super.getNextPage();
    }

    @Override
    @JsonIgnore
    public boolean isIsFirstPage() {
        return super.isIsFirstPage();
    }

    @Override
    @JsonIgnore
    public boolean isIsLastPage() {
        return super.isIsLastPage();
    }

    @Override
    @JsonIgnore
    public boolean isHasPreviousPage() {
        return super.isHasPreviousPage();
    }

    @Override
    @JsonIgnore
    public boolean isHasNextPage() {
        return super.isHasNextPage();
    }

    @Override
    @JsonIgnore
    public int getNavigatePages() {
        return super.getNavigatePages();
    }

    @Override
    @JsonIgnore
    public int[] getNavigatepageNums() {
        return super.getNavigatepageNums();
    }

    @Override
    @JsonIgnore
    public int getNavigateFirstPage() {
        return super.getNavigateFirstPage();
    }

    @Override
    @JsonIgnore
    public int getNavigateLastPage() {
        return super.getNavigateLastPage();
    }
}
