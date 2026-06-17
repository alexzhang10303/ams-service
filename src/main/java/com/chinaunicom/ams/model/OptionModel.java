package com.chinaunicom.ams.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Data
public class OptionModel {

    @JsonIgnore
    private Long id;

    @JsonIgnore
    private Long parentId;

    private Long value;

    private Long key;

    private String title;

    private List<OptionModel> children;


    /**
     * 递归分配子节点
     *
     * @param all 所有节点
     * @return 根节点信息
     */
    public void recursiveChildren(List<OptionModel> all) {
        List<OptionModel> children = all.stream().filter(m -> Objects.equals(m.getParentId(), this.getId()))
                .map(
                        n -> {
                            n.recursiveChildren(all);
                            return n;
                        }
                ).collect(Collectors.toList());
        this.setChildren(children);
    }
}
