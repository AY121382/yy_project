package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;



/**
 * 员工实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id; //ID
    private String username; //用户名
    private String password; //密码
    private String name; //姓名
    private Short gender; //性别 , 1 男, 2 女
    private int roleId; //角色ID 1 管理员 2 企业 3 开发者
    private LocalDateTime createTime; //创建时间
    private LocalDateTime updateTime; //修改时间
}
