package com.ace_brn.JJLCLogisticBackend.common;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        LocalDateTime timestamp,
        int statusCode,
        String message,
        T data
) {
    public static <T> ApiResponse <T> success(T data){
        return new ApiResponse<>(
                LocalDateTime.now(),
                200,
                "Success",
                data
        );
    }

}
