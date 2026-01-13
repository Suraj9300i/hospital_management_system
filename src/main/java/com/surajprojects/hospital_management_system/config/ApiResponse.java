package com.surajprojects.hospital_management_system.config;

import lombok.Getter;

import java.time.Instant;

@Getter
public class ApiResponse<T> {
    private final boolean success;
    private final String message;
    private final T data;
    private final Object errors;
    private final Instant timestamp;

    private ApiResponse(boolean success, String message, T data, Object errors){
        this.success = success;
        this.message = message;
        this.data = data;
        this.errors = errors;
        this.timestamp = Instant.now();
    }

    public static <T> ApiResponse<T> success(String message, T data){
        return new ApiResponse<>(true, message, data, null);
    }

    public static ApiResponse<Void> error(String message, Object error){
        return new ApiResponse<>(false, message, null, error);
    }
}
