package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IndustryTrend {

    private int trendId;//行业动态id
    private Integer createdBy;//发布者
    private String title;//标题
    private String content;//内容
    private Timestamp createdAt;//创建时间
    private Timestamp updatedAt;//更新时间

}
