package com.referentiel.ma.dto;

import com.referentiel.ma.entity.Package;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackageDto {

    private Long id;
    private String code;
    private String nom;
    private List<String> codesCommission;

    public static PackageDto fromEntity(Package entity) {
        if (entity == null) {
            return null;
        }
        return new PackageDto(entity.getId(), entity.getCode(), entity.getNom(), entity.getCodesCommission());
    }

    public Package toEntity() {
        Package entity = new Package();
        entity.setId(this.id);
        entity.setCode(this.code);
        entity.setNom(this.nom);
        entity.setCodesCommission(this.codesCommission);
        entity.setActif(true);
        return entity;
    }
}
