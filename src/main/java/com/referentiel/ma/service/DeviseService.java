package com.referentiel.ma.service;

import com.referentiel.ma.dto.DeviseDto;
import com.referentiel.ma.entity.Devise;
import com.referentiel.ma.repository.DeviseRepository;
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
public class DeviseService {

    private final DeviseRepository deviseRepository;

    /**
     * Récupère toutes les devises actives
     */
    @Transactional(readOnly = true)
    public List<DeviseDto> findAllActives() {
        log.info("Récupération de toutes les devises actives");
        return deviseRepository.findByActifTrue()
                .stream()
                .map(DeviseDto::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Récupère une devise par son code
     */
    @Transactional(readOnly = true)
    public Optional<DeviseDto> findByCode(String code) {
        log.info("Recherche de la devise avec le code: {}", code);
        return deviseRepository.findByCodeAndActifTrue(code)
                .map(DeviseDto::fromEntity);
    }

    /**
     * Crée une nouvelle devise
     */
    public DeviseDto create(DeviseDto dto) {
        log.info("Création d'une nouvelle devise: {}", dto.getCode());
        
        if (deviseRepository.existsByCode(dto.getCode())) {
            throw new IllegalArgumentException("Une devise avec ce code existe déjà: " + dto.getCode());
        }
        
        Devise entity = dto.toEntity();
        Devise savedEntity = deviseRepository.save(entity);
        
        log.info("Devise créée avec succès: {}", savedEntity.getCode());
        return DeviseDto.fromEntity(savedEntity);
    }
}
