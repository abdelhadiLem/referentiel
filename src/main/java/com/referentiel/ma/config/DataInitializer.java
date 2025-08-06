package com.referentiel.ma.config;

import com.referentiel.ma.entity.Devise;
import com.referentiel.ma.entity.MotifDerogation;
import com.referentiel.ma.entity.Package;
import com.referentiel.ma.repository.DeviseRepository;
import com.referentiel.ma.repository.MotifDerogationRepository;
import com.referentiel.ma.repository.PackageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final MotifDerogationRepository motifDerogationRepository;
    private final PackageRepository packageRepository;
    private final DeviseRepository deviseRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Initialisation des données de référentiel...");
        
        initializeMotifDerogation();
        initializePackages();
        initializeDevises();
        
        log.info("Initialisation des données terminée.");
    }

    /**
     * RG1: Injection du référentiel "motif de la dérogation"
     */
    private void initializeMotifDerogation() {
        log.info("Initialisation des motifs de dérogation...");
        
        List<MotifDerogation> motifs = Arrays.asList(
            new MotifDerogation("JPO", "Journée porte ouverte"),
            new MotifDerogation("GC", "Geste commercial"),
            new MotifDerogation("PAR", "Parrainage"),
            new MotifDerogation("CC", "Campagne/Challenge")
        );

        for (MotifDerogation motif : motifs) {
            if (!motifDerogationRepository.existsByCode(motif.getCode())) {
                motifDerogationRepository.save(motif);
                log.info("Motif de dérogation créé: {} - {}", motif.getCode(), motif.getLibelle());
            }
        }
    }

    /**
     * RG2: Injection du référentiel packages + Code commission
     */
    private void initializePackages() {
        log.info("Initialisation des packages...");
        
        List<Package> packages = Arrays.asList(
            new Package("SMART", "Forfait SMART", Arrays.asList("PKFM31", "PKFM34", "PKFM35")),
            new Package("BOOST", "Forfait BOOST", Arrays.asList("PKFM32")),
            new Package("ULTIM", "Forfait ULTIM", Arrays.asList("PKFM33")),
            new Package("HORIZON_GOLD", "Horizon gold", Arrays.asList("PALIZING"))
        );

        for (Package packageEntity : packages) {
            if (!packageRepository.existsByCode(packageEntity.getCode())) {
                packageRepository.save(packageEntity);
                log.info("Package créé: {} - {} avec codes commission: {}", 
                    packageEntity.getCode(), 
                    packageEntity.getNom(), 
                    packageEntity.getCodesCommission());
            }
        }
    }

    /**
     * RG3: Injection du référentiel devise
     */
    private void initializeDevises() {
        log.info("Initialisation des devises...");
        
        List<Devise> devises = Arrays.asList(
            new Devise("MAD", "Dirham marocain", "DH"),
            new Devise("EUR", "Euro", "€"),
            new Devise("USD", "Dollar américain", "$")
        );

        for (Devise devise : devises) {
            if (!deviseRepository.existsByCode(devise.getCode())) {
                deviseRepository.save(devise);
                log.info("Devise créée: {} - {} ({})", devise.getCode(), devise.getLibelle(), devise.getSymbole());
            }
        }
    }
}
