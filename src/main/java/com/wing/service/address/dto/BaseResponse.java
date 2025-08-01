package com.wing.service.address.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BaseResponse<T> {
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime timestamp = LocalDateTime.now();
    private String errorCode;
    private String message;
    private T data;

    public static <T> BaseResponse<T> success(String message, T data) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setErrorCode("SUC-000");
        response.setMessage(message);
        response.setData(data);
        return response;
    }

    public static <T> BaseResponse<T> error(String errorCode, String message) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setErrorCode(errorCode);
        response.setMessage(message);
        return response;
    }
}