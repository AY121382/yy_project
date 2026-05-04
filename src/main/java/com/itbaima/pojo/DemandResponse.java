package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DemandResponse {
    private int responseId;//响应id
    private Integer demandId;//需求id
    private Integer developerId;//开发者id
    private String solutionOutline;//解决方案概述
    private String testEnvironment;//测试环境
    private String expectedResult;//预期结果
    private LocalDateTime createdAt;//创建时间
    private LocalDateTime updatedAt;//更新时间
}
