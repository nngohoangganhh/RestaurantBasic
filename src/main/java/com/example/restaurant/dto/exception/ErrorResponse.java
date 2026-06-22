package com.example.restaurant.dto.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ErrorResponse {
    private String status;
    private int code;
    private String message;
    private LocalDateTime timestamp;
}
