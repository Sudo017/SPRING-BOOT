package com.example.demo.dto;

import com.example.demo.entity.Equipement;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EquipementRequestDto(@NotBlank @Size(max = 100) String libelle) {

    public Equipement toEntity() {
        Equipement equipement = new Equipement();
        equipement.setLibelle(libelle);
        return equipement;
    }
}
