package com.referentiel.ma.dto;

import com.referentiel.ma.entity.Devise;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviseDto {

    private Long id;
    private String code;
    private String libelle;
    private String symbole;

    public static DeviseDto fromEntity(Devise entity) {
        if (entity == null) {
            return null;
        }
        return new DeviseDto(entity.getId(), entity.getCode(), entity.getLibelle(), entity.getSymbole());
    }

    public Devise toEntity() {
        Devise entity = new Devise();
        entity.setId(this.id);
        entity.setCode(this.code);
        entity.setLibelle(this.libelle);
        entity.setSymbole(this.symbole);
        entity.setActif(true);
        return entity;
    }
}
