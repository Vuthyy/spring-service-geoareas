package com.wing.service.address.repository;

import com.wing.service.address.entity.CommuneEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CommuneRepository extends JpaRepository<CommuneEntity, Long> {
    Optional<CommuneEntity> findByCode(String code);
    List<CommuneEntity> findByDistrictCode(String districtCode);
}
