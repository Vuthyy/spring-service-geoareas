package com.wing.service.address.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeoResponseDTO {
    private String code;
    private String nameKm;    // Khmer name
    private String nameEn;    // English name
    private String type;      // Administrative type
    private String parentCode; // Parent entity code for hierarchy
}
