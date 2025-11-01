package com.example.demo.model;


import java.time.LocalDateTime;
import lombok.Data;

@Data
public class FileResponse {
    private long id;
    private String fileName;
    private String fileType;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}