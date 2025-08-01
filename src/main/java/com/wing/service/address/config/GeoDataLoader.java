package com.wing.service.address.config;

import com.wing.service.address.entity.*;
import com.wing.service.address.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

@Slf4j
@Component
@RequiredArgsConstructor
public class GeoDataLoader implements CommandLineRunner {

    private final CountryRepository countryRepo;
    private final ProvinceRepository provinceRepo;
    private final DistrictRepository districtRepo;
    private final CommuneRepository communeRepo;
    private final VillageRepository villageRepo;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Start loading geo data...");

        // Create Cambodia country first since it's not in CSV
        createCambodiaCountry();

        loadProvinces();
        loadDistricts();
        loadCommunes();
        loadVillages();

        log.info("Finished loading geo data.");
    }

    private void createCambodiaCountry() {
        // Check if Cambodia already exists
        if (countryRepo.findByCode("KH").isEmpty()) {
            CountryEntity cambodia = CountryEntity.builder()
                    .code("KH")
                    .nameKm("កម្ពុជា")
                    .nameEn("Cambodia")
                    .type("ប្រទេស")
                    .build();
            countryRepo.save(cambodia);
            log.info("Created Cambodia country record");
        }
    }

    private void loadProvinces() throws Exception {
        log.info("Loading provinces...");
        try (var reader = new BufferedReader(new InputStreamReader(
                new ClassPathResource("data/provinces.csv").getInputStream(), StandardCharsets.UTF_8))) {

            CountryEntity cambodia = countryRepo.findByCode("KH")
                    .orElseThrow(() -> new RuntimeException("Cambodia country not found"));

            List<ProvinceEntity> provinces = reader.lines()
                    .skip(1) // Skip header
                    .filter(line -> !line.trim().isEmpty()) // Skip empty lines
                    .map(line -> {
                        String[] parts = parseCsvLine(line);
                        if (parts.length < 4) {
                            log.warn("Invalid province line: {}", line);
                            return null;
                        }

                        ProvinceEntity province = new ProvinceEntity();
                        province.setCode(parts[1].trim()); // code
                        province.setNameKm(parts[2].trim()); // name_km
                        province.setNameEn(parts[3].trim()); // name_en
                        province.setType(parts[0].trim()); // type
                        province.setCountry(cambodia);

                        return province;
                    })
                    .filter(Objects::nonNull)
                    .toList();

            provinceRepo.saveAll(provinces);
            log.info("Loaded {} provinces", provinces.size());
        }
    }

    private void loadDistricts() throws Exception {
        log.info("Loading districts...");
        try (var reader = new BufferedReader(new InputStreamReader(
                new ClassPathResource("data/districts.csv").getInputStream(), StandardCharsets.UTF_8))) {

            List<DistrictEntity> districts = reader.lines()
                    .skip(1) // Skip header
                    .filter(line -> !line.trim().isEmpty()) // Skip empty lines
                    .map(line -> {
                        String[] parts = parseCsvLine(line);
                        if (parts.length < 5) {
                            log.warn("Invalid district line: {}", line);
                            return null;
                        }

                        DistrictEntity district = new DistrictEntity();
                        district.setCode(parts[1].trim()); // code
                        district.setNameKm(parts[2].trim()); // name_km
                        district.setNameEn(parts[3].trim()); // name_en
                        district.setType(parts[0].trim()); // type

                        // Find province by code
                        ProvinceEntity province = provinceRepo.findByCode(parts[4].trim())
                                .orElseThrow(() -> new RuntimeException("Province not found: " + parts[4].trim()));
                        district.setProvince(province);

                        return district;
                    })
                    .filter(Objects::nonNull)
                    .toList();

            districtRepo.saveAll(districts);
            log.info("Loaded {} districts", districts.size());
        }
    }

    private void loadCommunes() throws Exception {
        log.info("Loading communes...");
        try (var reader = new BufferedReader(new InputStreamReader(
                new ClassPathResource("data/communes.csv").getInputStream(), StandardCharsets.UTF_8))) {

            List<CommuneEntity> communes = reader.lines()
                    .skip(1) // Skip header
                    .filter(line -> !line.trim().isEmpty()) // Skip empty lines
                    .map(line -> {
                        String[] parts = parseCsvLine(line);
                        if (parts.length < 6) {
                            log.warn("Invalid commune line: {}", line);
                            return null;
                        }

                        CommuneEntity commune = new CommuneEntity();
                        commune.setCode(parts[1].trim()); // code
                        commune.setNameKm(parts[2].trim()); // name_km
                        commune.setNameEn(parts[3].trim()); // name_en
                        commune.setType(parts[0].trim()); // type

                        // Find district by code
                        DistrictEntity district = districtRepo.findByCode(parts[5].trim())
                                .orElseThrow(() -> new RuntimeException("District not found: " + parts[5].trim()));
                        commune.setDistrict(district);

                        return commune;
                    })
                    .filter(Objects::nonNull)
                    .toList();

            communeRepo.saveAll(communes);
            log.info("Loaded {} communes", communes.size());
        }
    }

    private void loadVillages() throws Exception {
        log.info("Loading villages...");
        try (var reader = new BufferedReader(new InputStreamReader(
                new ClassPathResource("data/villages.csv").getInputStream(), StandardCharsets.UTF_8))) {

            List<VillageEntity> villages = reader.lines()
                    .skip(1) // Skip header
                    .filter(line -> !line.trim().isEmpty()) // Skip empty lines
                    .map(line -> {
                        String[] parts = parseCsvLine(line);
                        if (parts.length < 7) {
                            log.warn("Invalid village line: {}", line);
                            return null;
                        }

                        VillageEntity village = new VillageEntity();
                        village.setCode(parts[1].trim()); // code
                        village.setNameKm(parts[2].trim()); // name_km
                        village.setNameEn(parts[3].trim()); // name_en
                        village.setType(parts[0].trim()); // type

                        // Find commune by code
                        CommuneEntity commune = communeRepo.findByCode(parts[6].trim())
                                .orElseThrow(() -> new RuntimeException("Commune not found: " + parts[6].trim()));
                        village.setCommune(commune);

                        return village;
                    })
                    .filter(Objects::nonNull)
                    .toList();

            villageRepo.saveAll(villages);
            log.info("Loaded {} villages", villages.size());
        }
    }

    /**
     * Simple CSV parser that handles basic comma separation
     * For more complex CSV parsing (with quotes, escapes), consider using a library like OpenCSV
     */
    private String[] parseCsvLine(String line) {
        return line.split(",");
    }
}