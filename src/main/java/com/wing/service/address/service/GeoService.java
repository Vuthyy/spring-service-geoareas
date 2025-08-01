package com.wing.service.address.service;

import com.wing.service.address.dto.request.GeoRequestDTO;
import com.wing.service.address.dto.response.GeoResponseDTO;

import java.util.List;

public interface GeoService {

    List<GeoResponseDTO> getGeoTree(GeoRequestDTO request);
}
