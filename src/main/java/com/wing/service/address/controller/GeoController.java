package com.wing.service.address.controller;

import com.wing.service.address.dto.BaseResponse;
import com.wing.service.address.dto.request.GeoRequestDTO;
import com.wing.service.address.dto.response.GeoResponseDTO;
import com.wing.service.address.service.GeoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/geo")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Geo Management", description = "API for managing geographical administrative divisions")
public class GeoController {

    private final GeoService geoService;

    @GetMapping("/tree")
    @Operation(
            summary = "Get geographical administrative tree",
            description = "Retrieve hierarchical geographical data based on administrative level codes. " +
                    "Returns children of the most specific level provided, or all countries if no filter is applied."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Geo tree retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<BaseResponse<List<GeoResponseDTO>>> getTree(
            @Parameter(description = "Country code") @RequestParam(required = false) String countryCode,
            @Parameter(description = "Province code") @RequestParam(required = false) String provinceCode,
            @Parameter(description = "District code") @RequestParam(required = false) String districtCode,
            @Parameter(description = "Commune code") @RequestParam(required = false) String communeCode,
            @Parameter(description = "Village code") @RequestParam(required = false) String villageCode,
            @Parameter(description = "Language preference (km/en)") @RequestParam(defaultValue = "en") String language
    ) {
        try {
            GeoRequestDTO request = GeoRequestDTO.builder()
                    .countryCode(countryCode)
                    .provinceCode(provinceCode)
                    .districtCode(districtCode)
                    .communeCode(communeCode)
                    .villageCode(villageCode)
                    .build();

            log.debug("Getting geo tree with request: {}", request);
            List<GeoResponseDTO> geoTree = geoService.getGeoTree(request);

            String message = geoTree.isEmpty()
                    ? "No geographical data found for the specified criteria"
                    : String.format("Geo tree retrieved successfully (%d items)", geoTree.size());

            return ResponseEntity.ok(BaseResponse.success(message, geoTree));
        } catch (Exception e) {
            log.error("Error retrieving geo tree", e);
            return ResponseEntity.internalServerError()
                    .body(BaseResponse.error("ERR-001","Failed to retrieve geo tree: " + e.getMessage()));
        }
    }
}
