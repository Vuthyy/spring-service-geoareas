package com.wing.service.address.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Request DTO for geographical data filtering")
public class GeoRequestDTO {

    @Schema(description = "Country code (e.g., 'KH' for Cambodia)", example = "KH")
    private String countryCode;

    @Schema(description = "Province code (e.g., '01' for Banteay Meanchey)", example = "01")
    private String provinceCode;

    @Schema(description = "District code (e.g., '0102' for Mongkol Borei)", example = "0102")
    private String districtCode;

    @Schema(description = "Commune code (e.g., '010201' for Banteay Neang)", example = "010201")
    private String communeCode;

    @Schema(description = "Village code (e.g., '01020101' for Ou Thum)", example = "01020101")
    private String villageCode;

    @Schema(description = "Language preference for response (km/en)", example = "en", allowableValues = {"km", "en"})

    /**
     * Check if any filter is applied
     */
    public boolean hasAnyFilter() {
        return countryCode != null || provinceCode != null || districtCode != null ||
                communeCode != null || villageCode != null;
    }

    /**
     * Get the most specific level requested
     */
    public String getMostSpecificLevel() {
        if (villageCode != null) return "village";
        if (communeCode != null) return "commune";
        if (districtCode != null) return "district";
        if (provinceCode != null) return "province";
        if (countryCode != null) return "country";
        return "none";
    }
}