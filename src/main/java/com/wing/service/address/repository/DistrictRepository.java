package com.wing.service.address.repository;

import com.wing.service.address.entity.DistrictEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DistrictRepository extends JpaRepository<DistrictEntity, Long> {
    Optional<DistrictEntity> findByCode(String code);
    List<DistrictEntity> findByProvinceCode(String provinceCode);
}
