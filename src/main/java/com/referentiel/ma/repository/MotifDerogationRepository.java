package com.referentiel.ma.repository;

import com.referentiel.ma.entity.MotifDerogation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MotifDerogationRepository extends JpaRepository<MotifDerogation, Long> {

    /**
     * Trouve tous les motifs de dérogation actifs
     */
    List<MotifDerogation> findByActifTrue();

    /**
     * Trouve un motif de dérogation par son code
     */
    Optional<MotifDerogation> findByCode(String code);

    /**
     * Trouve un motif de dérogation actif par son code
     */
    Optional<MotifDerogation> findByCodeAndActifTrue(String code);

    /**
     * Vérifie si un code existe déjà
     */
    boolean existsByCode(String code);
}
