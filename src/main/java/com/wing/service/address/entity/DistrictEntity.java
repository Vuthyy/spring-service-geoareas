package com.wing.service.address.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "districts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "code")
public class DistrictEntity {

    @Id
    private String code; // Use code as primary key (e.g., "0102")

    @Column(nullable = false)
    private String nameKm; // Khmer name

    @Column(nullable = false)
    private String nameEn; // English name

    @Column(nullable = false)
    private String type; // e.g., "ស្រុក" for district in Khmer

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "province_code", nullable = false)
    private ProvinceEntity province;
}
