package com.tkayn.yoedu_day1.common;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ApiRespone<T>(boolean success,String message, T data, LocalDateTime timestamp) {
    public static <T> ApiRespone<T> success(String message,T data) {
        return new ApiRespone<T>(true,message,data,LocalDateTime.now());
    }
    public static <T> ApiRespone<T> success(T data) {
        return success("Success",data);
    }

    public static ApiRespone<Void> successMessage(String message) {
        return success(message,null);
    }

    public static ApiRespone<Void> error(String message) {
        return new ApiRespone<>(false,message,null,LocalDateTime.now());
    }

    public static <T> ApiRespone<T> error(String message,T data) {
        return new ApiRespone<>(false,message,data,LocalDateTime.now());
    }
}
