package com.referentiel.ma.controller;

import com.referentiel.ma.dto.DeviseDto;
import com.referentiel.ma.service.DeviseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referentiels/devises")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class DeviseController {

    private final DeviseService deviseService;

    /**
     * GET /api/referentiels/devises
     * Récupère toutes les devises actives
     */
    @GetMapping
    public ResponseEntity<List<DeviseDto>> getAllDevises() {
        log.info("GET /api/referentiels/devises - Récupération de toutes les devises");
        List<DeviseDto> devises = deviseService.findAllActives();
        return ResponseEntity.ok(devises);
    }

    /**
     * GET /api/referentiels/devises/{code}
     * Récupère une devise par son code
     */
    @GetMapping("/{code}")
    public ResponseEntity<DeviseDto> getDeviseByCode(@PathVariable String code) {
        log.info("GET /api/referentiels/devises/{} - Récupération de la devise", code);
        return deviseService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/referentiels/devises
     * Crée une nouvelle devise
     */
    @PostMapping
    public ResponseEntity<DeviseDto> createDevise(@RequestBody DeviseDto deviseDto) {
        log.info("POST /api/referentiels/devises - Création d'une nouvelle devise: {}", deviseDto.getCode());
        try {
            DeviseDto createdDevise = deviseService.create(deviseDto);
            return ResponseEntity.ok(createdDevise);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la création de la devise: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
