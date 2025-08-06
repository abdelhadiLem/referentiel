package com.referentiel.ma.repository;

import com.referentiel.ma.entity.Devise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeviseRepository extends JpaRepository<Devise, Long> {

    /**
     * Trouve toutes les devises actives
     */
    List<Devise> findByActifTrue();

    /**
     * Trouve une devise par son code
     */
    Optional<Devise> findByCode(String code);

    /**
     * Trouve une devise active par son code
     */
    Optional<Devise> findByCodeAndActifTrue(String code);

    /**
     * Vérifie si un code existe déjà
     */
    boolean existsByCode(String code);
}
