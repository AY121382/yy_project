package com.itbaima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class File {
    private int fileId;
    private User user;
    private int relatedId;
    private String relatedType;
    private String filePath;
    private Timestamp uploadedAt;
}
