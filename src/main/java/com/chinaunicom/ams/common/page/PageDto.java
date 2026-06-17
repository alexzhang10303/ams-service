package com.chinaunicom.ams.common.page;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

/**
 * 分页基础类
 */
@Data
public class PageDto {

    private Integer current = 1; // 当前页

    private Integer pageSize = -1; // 每页大小

    @javax.persistence.Transient
    @JsonIgnore
    public PageModel getPageModel() {
        return new PageModel(current, pageSize);
    }
}
