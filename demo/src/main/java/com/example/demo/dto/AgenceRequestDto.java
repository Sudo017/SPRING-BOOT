package com.example.demo.dto;

import com.example.demo.entity.Agence;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AgenceRequestDto(
        @NotBlank @Size(max = 100) String nom,
        @Size(max = 100) String ville,
        @Size(max = 255) String adresse,
        @Size(max = 30) String telephone) {

    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        return agence;
    }
}
