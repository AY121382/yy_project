package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    private int notificationId;
    private User user;
    private String message;
    private boolean isRead;
    private Timestamp createdAt;

}
