package com.referentiel.ma.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "devise")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Devise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false, length = 3)
    private String code;

    @Column(name = "libelle", nullable = false, length = 100)
    private String libelle;

    @Column(name = "symbole", length = 5)
    private String symbole;

    @Column(name = "actif", nullable = false)
    private Boolean actif = true;

    public Devise(String code, String libelle, String symbole) {
        this.code = code;
        this.libelle = libelle;
        this.symbole = symbole;
        this.actif = true;
    }
}
