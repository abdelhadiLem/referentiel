package com.referentiel.ma.dto;

import com.referentiel.ma.entity.MotifDerogation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MotifDerogationDto {

    private Long id;
    private String code;
    private String libelle;

    public static MotifDerogationDto fromEntity(MotifDerogation entity) {
        if (entity == null) {
            return null;
        }
        return new MotifDerogationDto(entity.getId(), entity.getCode(), entity.getLibelle());
    }

    public MotifDerogation toEntity() {
        MotifDerogation entity = new MotifDerogation();
        entity.setId(this.id);
        entity.setCode(this.code);
        entity.setLibelle(this.libelle);
        entity.setActif(true);
        return entity;
    }
}
