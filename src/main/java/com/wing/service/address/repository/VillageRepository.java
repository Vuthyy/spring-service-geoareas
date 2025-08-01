package com.wing.service.address.repository;

import com.wing.service.address.entity.VillageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VillageRepository extends JpaRepository<VillageEntity, Long> {
    Optional<VillageEntity> findByCode(String code);
    List<VillageEntity> findByCommuneCode(String communeCode);
}
