package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Role {
    private int roleId;//角色id
    private String roleName;//角色名称
    private String description;//描述
}

