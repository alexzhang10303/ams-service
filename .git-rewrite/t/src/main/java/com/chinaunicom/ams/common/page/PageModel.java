package com.chinaunicom.ams.common.page;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Transient;

/**
 * 分页基础类：所有需要分页查询的类必须继承PageModel
 */
@Data
@NoArgsConstructor
public class PageModel {

    @Transient
    @JsonIgnore
    private Integer page = 1;       // 当前页
    @Transient
    @JsonIgnore
    private Integer pageSize = 10;  // 每页大小
    @Transient
    @JsonIgnore
    private Integer startRow;       // 开始条数


    public PageModel(Integer page, Integer pageSize) {
        this.page = page;
        this.pageSize = pageSize;
        this.startRow = (page - 1) * pageSize;
    }

}
