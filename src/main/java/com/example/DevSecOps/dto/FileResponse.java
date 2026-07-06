package com.example.DevSecOps.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileResponse {
    private Long id;
    private String originalFileName;
    private String storedFileName;
    private String fileType;
    private Long fileSize;
    private String scanStatus;
    private LocalDateTime uploadDate;
    private String uploadedBy;
}
