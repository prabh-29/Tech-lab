package com.learn.open_api_lab.common;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;

@Data
@Builder
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private ErrorResponse error;

    public static <T> ApiResponse<T> success(T data){
        return ApiResponse.<T>builder()
                .success(true)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> error(Exception ex, String message, HttpStatus statusCode){
        return ApiResponse.<T>builder()
                .success(false)
                .ErrorResponse( ErrorResponse.create(ex, statusCode, message ))
                .build();
    }
}
