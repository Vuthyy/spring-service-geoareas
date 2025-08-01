package com.wing.service.address.dto;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private String status;
    private String statusMsg;
    private int txnStatus;
    private T data;

    public ApiResponse(String status, String statusMsg, int txnStatus, T data) {
        this.status = status;
        this.statusMsg = statusMsg;
        this.txnStatus = txnStatus;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(String statusMsg, T data) {
        return new ApiResponse<>("success", statusMsg, 200, data);
    }

    public static <T> ApiResponse<T> error(String statusMsg, int txnStatus, T data) {
        return new ApiResponse<>("error", statusMsg, txnStatus, data);
    }
}