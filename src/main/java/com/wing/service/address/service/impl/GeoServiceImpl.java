package com.wing.service.address.service.impl;

import com.wing.service.address.dto.request.GeoRequestDTO;
import com.wing.service.address.dto.response.GeoResponseDTO;
import com.wing.service.address.entity.*;
import com.wing.service.address.repository.*;
import com.wing.service.address.service.GeoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GeoServiceImpl implements GeoService {

    private final CountryRepository countryRepo;
    private final ProvinceRepository provinceRepo;
    private final DistrictRepository districtRepo;
    private final CommuneRepository communeRepo;
    private final VillageRepository villageRepo;

    @Override
    public List<GeoResponseDTO> getGeoTree(GeoRequestDTO request) {
        if (request == null) {
            return getAllCountries();
        }

        // Handle the most specific level first
        if (request.getVillageCode() != null) {
            return villageRepo.findByCode(request.getVillageCode())
                    .map(village -> List.of(createGeoResponse(village)))
                    .orElse(List.of());
        }

        if (request.getCommuneCode() != null) {
            return villageRepo.findByCommuneCode(request.getCommuneCode())
                    .stream()
                    .map(this::createGeoResponse)
                    .toList();
        }

        if (request.getDistrictCode() != null) {
            return communeRepo.findByDistrictCode(request.getDistrictCode())
                    .stream()
                    .map(this::createGeoResponse)
                    .toList();
        }

        if (request.getProvinceCode() != null) {
            return districtRepo.findByProvinceCode(request.getProvinceCode())
                    .stream()
                    .map(this::createGeoResponse)
                    .toList();
        }

        if (request.getCountryCode() != null) {
            return provinceRepo.findByCountryCode(request.getCountryCode())
                    .stream()
                    .map(this::createGeoResponse)
                    .toList();
        }

        return getAllCountries();
    }

    private List<GeoResponseDTO> getAllCountries() {
        return countryRepo.findAll().stream()
                .map(this::createGeoResponse)
                .toList();
    }

    private GeoResponseDTO createGeoResponse(Object entity) {
        if (entity instanceof CountryEntity country) {
            return GeoResponseDTO.builder()
                    .code(country.getCode())
                    .nameKm(country.getNameKm())
                    .nameEn(country.getNameEn())
                    .type(country.getType())
                    .build();
        } else if (entity instanceof ProvinceEntity province) {
            return GeoResponseDTO.builder()
                    .code(province.getCode())
                    .nameKm(province.getNameKm())
                    .nameEn(province.getNameEn())
                    .type(province.getType())
                    .parentCode(province.getCountry().getCode())
                    .build();
        } else if (entity instanceof DistrictEntity district) {
            return GeoResponseDTO.builder()
                    .code(district.getCode())
                    .nameKm(district.getNameKm())
                    .nameEn(district.getNameEn())
                    .type(district.getType())
                    .parentCode(district.getProvince().getCode())
                    .build();
        } else if (entity instanceof CommuneEntity commune) {
            return GeoResponseDTO.builder()
                    .code(commune.getCode())
                    .nameKm(commune.getNameKm())
                    .nameEn(commune.getNameEn())
                    .type(commune.getType())
                    .parentCode(commune.getDistrict().getCode())
                    .build();
        } else if (entity instanceof VillageEntity village) {
            return GeoResponseDTO.builder()
                    .code(village.getCode())
                    .nameKm(village.getNameKm())
                    .nameEn(village.getNameEn())
                    .type(village.getType())
                    .parentCode(village.getCommune().getCode())
                    .build();
        }

        throw new IllegalArgumentException("Unsupported entity type: " + entity.getClass());
    }
}