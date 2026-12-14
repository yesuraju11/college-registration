package com.infy.dto;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiResponse {

    private String message;
    private boolean status;
    private String code;
    private String url;
    private HttpStatus httpstatus;
    private LocalDateTime timestamp;
    private Object data;

    public ApiResponse(String message, boolean status, String code, String url,
                       HttpStatus httpstatus, LocalDateTime timestamp) {
        this(message, status, code, url, httpstatus, timestamp, null);
    }

    public ApiResponse(String message, boolean status, String code, String url,
                       HttpStatus httpstatus, LocalDateTime timestamp, Object data) {
        this.message = message;
        this.status = status;
        this.code = code;
        this.url = url;
        this.httpstatus = httpstatus;
        this.timestamp = timestamp;
        this.data = data;
    }
}