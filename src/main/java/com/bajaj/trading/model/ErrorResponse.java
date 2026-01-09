package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String status;   // "error"
    private String message;
    private String code;     // Error code like "VALIDATION_ERROR"
}
