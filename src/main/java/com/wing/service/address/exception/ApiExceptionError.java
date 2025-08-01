package com.wing.service.address.exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiExceptionError {

    @JsonProperty("message")
    private String message;
    @JsonProperty("error_code")
    private String errorCode;
    @JsonProperty("status_code")
    private String statusCode;
    @JsonProperty("response_data")
    private Object responseData;
}
