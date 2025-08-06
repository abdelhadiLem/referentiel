package com.referentiel.ma.controller;

import com.referentiel.ma.dto.DeviseDto;
import com.referentiel.ma.dto.MotifDerogationDto;
import com.referentiel.ma.dto.PackageDto;
import com.referentiel.ma.service.DeviseService;
import com.referentiel.ma.service.MotifDerogationService;
import com.referentiel.ma.service.PackageService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referentiels")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ReferentielController {

    private final MotifDerogationService motifDerogationService;
    private final PackageService packageService;
    private final DeviseService deviseService;

    /**
     * GET /api/referentiels/all
     * Récupère tous les référentiels en une seule API
     * Pratique pour l'initialisation des formulaires côté frontend
     */
    @GetMapping("/all")
    public ResponseEntity<ReferentielComplet> getAllReferentiels() {
        log.info("GET /api/referentiels/all - Récupération de tous les référentiels");
        
        ReferentielComplet referentiels = new ReferentielComplet();
        referentiels.setMotifsDerogation(motifDerogationService.findAllActifs());
        referentiels.setPackages(packageService.findAllActifs());
        referentiels.setDevises(deviseService.findAllActives());
        
        return ResponseEntity.ok(referentiels);
    }

    /**
     * DTO pour retourner tous les référentiels
     */
    @Data
    public static class ReferentielComplet {
        private List<MotifDerogationDto> motifsDerogation;
        private List<PackageDto> packages;
        private List<DeviseDto> devises;
    }

    /**
     * GET /api/referentiels/packages/{packageCode}/codes-commission
     * API utilitaire pour récupérer directement les codes commission
     * selon le mapping défini en RG2
     */
    @GetMapping("/packages/{packageCode}/codes-commission")
    public ResponseEntity<List<String>> getCodesCommissionForPackage(@PathVariable String packageCode) {
        log.info("Récupération des codes commission pour le package: {}", packageCode);
        List<String> codesCommission = packageService.getCodesCommissionByPackageCode(packageCode);
        
        if (codesCommission.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(codesCommission);
    }
}
