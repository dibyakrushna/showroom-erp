package com.showroom.erp.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        boolean success,
        String message,
        String errorCode,
        Map<String, String> errors,
        String path,
        LocalDateTime timestamp
) {

    public static ErrorResponse of(String message, String errorCode, String path) {
        return new ErrorResponse(false, message, errorCode, null, path, LocalDateTime.now());
    }

    public static ErrorResponse of(String message, String errorCode, Map<String, String> errors, String path) {
        return new ErrorResponse(false, message, errorCode, errors, path, LocalDateTime.now());
    }
}
