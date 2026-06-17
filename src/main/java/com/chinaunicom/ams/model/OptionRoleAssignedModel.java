package com.chinaunicom.ams.model;

import com.chinaunicom.ams.common.page.PageModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @description: 角色分配菜单
 * @date: 012 2020-11-12 下午 10:45
 * @copyright: Caozhitong 2020, All Rights Reserved.
 */
@Data
public class OptionRoleAssignedModel extends PageModel {
    @JsonIgnore
    private Integer id;

    @JsonIgnore
    private Integer parentId;

    private String name;

    private boolean checked;

    private List<OptionRoleAssignedModel> children;


    /**
     * 递归分配子节点
     *
     * @param all 所有节点
     * @return 根节点信息
     */
    public void recursiveAssigneChildren(List<OptionRoleAssignedModel> all) {
        List<OptionRoleAssignedModel> children = all.stream().filter(m -> Objects.equals(m.getParentId(), this.getId()))
                .map(
                        n -> {
                            n.recursiveAssigneChildren(all);
                            return n;
                        }
                ).collect(Collectors.toList());
        this.setChildren(children);
    }

}
