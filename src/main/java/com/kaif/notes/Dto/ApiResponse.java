package com.kaif.notes.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

    private int status;
    private String error;      // null for success
    private String message;
    private String path;
    private Object data;       // <-- ADD THIS (important)
    private LocalDateTime timestamp;
}