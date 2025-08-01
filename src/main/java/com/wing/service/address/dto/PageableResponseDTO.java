package com.wing.service.address.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageableResponseDTO<T> extends BaseResponse<T> {
    private Integer totalPages;
    private Long totalElements;
    private Integer size;
    private Integer page;
    private Boolean empty;

    public static <T> PageableResponseDTO<T> success(String message, T data, Page<?> page) {
        PageableResponseDTO<T> response = new PageableResponseDTO<>();
        response.setErrorCode("SUC-000");
        response.setMessage(message);
        response.setData(data);
        response.setPaginationFields(page);
        return response;
    }

    private void setPaginationFields(Page<?> page) {
        this.totalPages = page.getTotalPages();
        this.totalElements = page.getTotalElements();
        this.size = page.getSize();
        this.page = page.getNumber();
        this.empty = page.isEmpty();
    }
}