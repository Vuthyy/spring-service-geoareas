package com.wing.service.address.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "provinces")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "code")
public class ProvinceEntity {

    @Id
    private String code; // Use code as primary key (e.g., "01")

    @Column(nullable = false)
    private String nameKm; // Khmer name

    @Column(nullable = false)
    private String nameEn; // English name

    @Column(nullable = false)
    private String type; // e.g., "ខេត្ត" for province in Khmer

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_code", nullable = false)
    private CountryEntity country;
}
