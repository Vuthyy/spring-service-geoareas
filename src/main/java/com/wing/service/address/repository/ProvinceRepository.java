package com.wing.service.address.repository;

import com.wing.service.address.entity.ProvinceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProvinceRepository extends JpaRepository<ProvinceEntity, Long> {
    Optional<ProvinceEntity> findByCode(String code);
    List<ProvinceEntity> findByCountryCode(String countryCode);
}