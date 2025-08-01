package com.wing.service.address.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "communes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "code")
public class CommuneEntity {

    @Id
    private String code; // Use code as primary key (e.g., "010201")

    @Column(nullable = false)
    private String nameKm; // Khmer name

    @Column(nullable = false)
    private String nameEn; // English name

    @Column(nullable = false)
    private String type; // e.g., "ឃុំ" for commune in Khmer

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "district_code", nullable = false)
    private DistrictEntity district;
}
