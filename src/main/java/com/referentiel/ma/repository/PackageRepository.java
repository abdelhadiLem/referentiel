package com.referentiel.ma.repository;

import com.referentiel.ma.entity.Package;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PackageRepository extends JpaRepository<Package, Long> {

    /**
     * Trouve tous les packages actifs
     */
    List<Package> findByActifTrue();

    /**
     * Trouve un package par son code
     */
    Optional<Package> findByCode(String code);

    /**
     * Trouve un package actif par son code
     */
    Optional<Package> findByCodeAndActifTrue(String code);

    /**
     * Vérifie si un code existe déjà
     */
    boolean existsByCode(String code);

    /**
     * Trouve un package par son nom
     */
    Optional<Package> findByNom(String nom);
}
