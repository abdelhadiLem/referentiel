package com.referentiel.ma.controller;

import com.referentiel.ma.dto.MotifDerogationDto;
import com.referentiel.ma.service.MotifDerogationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referentiels/motifs-derogation")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class MotifDerogationController {

    private final MotifDerogationService motifDerogationService;

    /**
     * GET /api/referentiels/motifs-derogation
     * Récupère tous les motifs de dérogation actifs
     */
    @GetMapping
    public ResponseEntity<List<MotifDerogationDto>> getAllMotifs() {
        log.info("GET /api/referentiels/motifs-derogation - Récupération de tous les motifs");
        List<MotifDerogationDto> motifs = motifDerogationService.findAllActifs();
        return ResponseEntity.ok(motifs);
    }

    /**
     * GET /api/referentiels/motifs-derogation/{code}
     * Récupère un motif de dérogation par son code
     */
    @GetMapping("/{code}")
    public ResponseEntity<MotifDerogationDto> getMotifByCode(@PathVariable String code) {
        log.info("GET /api/referentiels/motifs-derogation/{} - Récupération du motif", code);
        return motifDerogationService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/referentiels/motifs-derogation
     * Crée un nouveau motif de dérogation
     */
    @PostMapping
    public ResponseEntity<MotifDerogationDto> createMotif(@RequestBody MotifDerogationDto motifDto) {
        log.info("POST /api/referentiels/motifs-derogation - Création d'un nouveau motif: {}", motifDto.getCode());
        try {
            MotifDerogationDto createdMotif = motifDerogationService.create(motifDto);
            return ResponseEntity.ok(createdMotif);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la création du motif: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
