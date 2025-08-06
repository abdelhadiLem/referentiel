package com.referentiel.ma.service;

import com.referentiel.ma.dto.PackageDto;
import com.referentiel.ma.entity.Package;
import com.referentiel.ma.repository.PackageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PackageService {

    private final PackageRepository packageRepository;

    /**
     * Récupère tous les packages actifs
     */
    @Transactional(readOnly = true)
    public List<PackageDto> findAllActifs() {
        log.info("Récupération de tous les packages actifs");
        return packageRepository.findByActifTrue()
                .stream()
                .map(PackageDto::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un package par son code
     */
    @Transactional(readOnly = true)
    public Optional<PackageDto> findByCode(String code) {
        log.info("Recherche du package avec le code: {}", code);
        return packageRepository.findByCodeAndActifTrue(code)
                .map(PackageDto::fromEntity);
    }

    /**
     * Récupère les codes commission d'un package
     */
    @Transactional(readOnly = true)
    public List<String> getCodesCommissionByPackageCode(String packageCode) {
        log.info("Récupération des codes commission pour le package: {}", packageCode);
        return packageRepository.findByCodeAndActifTrue(packageCode)
                .map(Package::getCodesCommission)
                .orElse(List.of());
    }

    /**
     * Crée un nouveau package
     */
    public PackageDto create(PackageDto dto) {
        log.info("Création d'un nouveau package: {}", dto.getCode());
        
        if (packageRepository.existsByCode(dto.getCode())) {
            throw new IllegalArgumentException("Un package avec ce code existe déjà: " + dto.getCode());
        }
        
        Package entity = dto.toEntity();
        Package savedEntity = packageRepository.save(entity);
        
        log.info("Package créé avec succès: {}", savedEntity.getCode());
        return PackageDto.fromEntity(savedEntity);
    }
}
