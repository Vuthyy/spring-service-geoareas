package com.wing.service.address.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "villages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "code")
public class VillageEntity {

    @Id
    private String code; // Use code as primary key (e.g., "01020101")

    @Column(nullable = false)
    private String nameKm; // Khmer name

    @Column(nullable = false)
    private String nameEn; // English name

    @Column(nullable = false)
    private String type; // e.g., "ភូមិ" for village in Khmer

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commune_code", nullable = false)
    private CommuneEntity commune;
}
