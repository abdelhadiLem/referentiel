package com.referentiel.ma.controller;

import com.referentiel.ma.dto.PackageDto;
import com.referentiel.ma.service.PackageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referentiels/packages")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class PackageController {

    private final PackageService packageService;

    /**
     * GET /api/referentiels/packages
     * Récupère tous les packages actifs
     */
    @GetMapping
    public ResponseEntity<List<PackageDto>> getAllPackages() {
        log.info("GET /api/referentiels/packages - Récupération de tous les packages");
        List<PackageDto> packages = packageService.findAllActifs();
        return ResponseEntity.ok(packages);
    }

    /**
     * GET /api/referentiels/packages/{code}
     * Récupère un package par son code
     */
    @GetMapping("/{code}")
    public ResponseEntity<PackageDto> getPackageByCode(@PathVariable String code) {
        log.info("GET /api/referentiels/packages/{} - Récupération du package", code);
        return packageService.findByCode(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/referentiels/packages/{code}/codes-commission
     * Récupère les codes commission d'un package
     */
    @GetMapping("/{code}/codes-commission")
    public ResponseEntity<List<String>> getCodesCommission(@PathVariable String code) {
        log.info("GET /api/referentiels/packages/{}/codes-commission - Récupération des codes commission", code);
        List<String> codesCommission = packageService.getCodesCommissionByPackageCode(code);
        if (codesCommission.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(codesCommission);
    }

    /**
     * POST /api/referentiels/packages
     * Crée un nouveau package
     */
    @PostMapping
    public ResponseEntity<PackageDto> createPackage(@RequestBody PackageDto packageDto) {
        log.info("POST /api/referentiels/packages - Création d'un nouveau package: {}", packageDto.getCode());
        try {
            PackageDto createdPackage = packageService.create(packageDto);
            return ResponseEntity.ok(createdPackage);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la création du package: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
