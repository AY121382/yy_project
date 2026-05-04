package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Announcement {
    private Integer announcementId;//id
    private Integer createdBy;//user_id
    private String title;//title
    private String content;//   content
    private Timestamp createdAt;//created_at
    private Timestamp updatedAt;//updated_at
}
