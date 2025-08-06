package com.referentiel.ma.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "motif_derogation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MotifDerogation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false, length = 50)
    private String code;

    @Column(name = "libelle", nullable = false, length = 100)
    private String libelle;

    @Column(name = "actif", nullable = false)
    private Boolean actif = true;

    public MotifDerogation(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
        this.actif = true;
    }
}
