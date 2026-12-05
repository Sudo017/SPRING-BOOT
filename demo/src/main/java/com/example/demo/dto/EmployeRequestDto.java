package com.example.demo.dto;

import com.example.demo.entity.Agence;
import com.example.demo.entity.Employe;
import com.example.demo.enums.RoleEmploye;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EmployeRequestDto(
        @NotBlank @Size(max = 100) String nom,
        @NotBlank @Size(max = 100) String prenom,
        @NotNull RoleEmploye role,
        @Positive Long agenceId) {

    public Employe toEntity() {
        Employe employe = new Employe();
        employe.setNom(nom);
        employe.setPrenom(prenom);
        employe.setRole(role);
        if (agenceId != null) {
            Agence agence = new Agence();
            agence.setIdAgence(agenceId);
            employe.setAgence(agence);
        }
        return employe;
    }
}
