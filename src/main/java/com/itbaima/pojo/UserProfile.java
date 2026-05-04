package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

/**
 * 用户实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {
    private int profileId;
    private User user;
    private String fullName;
    private String companyName;
    private String contactNumber;
    private String address;
    private Timestamp createdAt;
    private Timestamp updatedAt;

}
