package com.referentiel.ma.service;

import com.referentiel.ma.dto.MotifDerogationDto;
import com.referentiel.ma.entity.MotifDerogation;
import com.referentiel.ma.repository.MotifDerogationRepository;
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
public class MotifDerogationService {

    private final MotifDerogationRepository motifDerogationRepository;

    /**
     * Récupère tous les motifs de dérogation actifs
     */
    @Transactional(readOnly = true)
    public List<MotifDerogationDto> findAllActifs() {
        log.info("Récupération de tous les motifs de dérogation actifs");
        return motifDerogationRepository.findByActifTrue()
                .stream()
                .map(MotifDerogationDto::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un motif de dérogation par son code
     */
    @Transactional(readOnly = true)
    public Optional<MotifDerogationDto> findByCode(String code) {
        log.info("Recherche du motif de dérogation avec le code: {}", code);
        return motifDerogationRepository.findByCodeAndActifTrue(code)
                .map(MotifDerogationDto::fromEntity);
    }

    /**
     * Crée un nouveau motif de dérogation
     */
    public MotifDerogationDto create(MotifDerogationDto dto) {
        log.info("Création d'un nouveau motif de dérogation: {}", dto.getCode());
        
        if (motifDerogationRepository.existsByCode(dto.getCode())) {
            throw new IllegalArgumentException("Un motif de dérogation avec ce code existe déjà: " + dto.getCode());
        }
        
        MotifDerogation entity = dto.toEntity();
        MotifDerogation savedEntity = motifDerogationRepository.save(entity);
        
        log.info("Motif de dérogation créé avec succès: {}", savedEntity.getCode());
        return MotifDerogationDto.fromEntity(savedEntity);
    }
}
