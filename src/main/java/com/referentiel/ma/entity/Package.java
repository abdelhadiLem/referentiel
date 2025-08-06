package com.referentiel.ma.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "package")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Package {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false, length = 50)
    private String code;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "actif", nullable = false)
    private Boolean actif = true;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "package_code_commission", joinColumns = @JoinColumn(name = "package_id"))
    @Column(name = "code_commission")
    private List<String> codesCommission;

    public Package(String code, String nom, List<String> codesCommission) {
        this.code = code;
        this.nom = nom;
        this.codesCommission = codesCommission;
        this.actif = true;
    }
}
