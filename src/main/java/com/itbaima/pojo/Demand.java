package com.itbaima.pojo;

import java.util.Date;

public class Demand {
    private Integer demandId;
    private String title;  // 需求标题
    private String description;  // 需求描述
    private String industry;  // 行业类型
    private Date createTime;  // 发布时间
    private int createdBy;  // 发布需求的用户（企业）
}
