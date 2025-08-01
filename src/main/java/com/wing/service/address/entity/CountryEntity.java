package com.wing.service.address.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "countries")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "code")
public class CountryEntity {

    @Id
    private String code; // Use code as primary key (e.g., "KH" for Cambodia)

    @Column(nullable = false)
    private String nameKm; // Khmer name

    @Column(nullable = false)
    private String nameEn; // English name

    @Column(nullable = false)
    private String type; // e.g., "ប្រទេស" for country in Khmer
}