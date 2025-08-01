package com.wing.service.address.dto;

import lombok.Data;
import org.springframework.data.domain.Sort;

@Data
public class PageableRequestDTO {
    private Integer page = 0;
    private Integer size = 10;
    private String sortField;
    private Sort.Direction direction = Sort.Direction.DESC;
}