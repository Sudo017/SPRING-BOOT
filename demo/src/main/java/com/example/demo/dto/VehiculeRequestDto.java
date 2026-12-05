package com.example.demo.dto;

import com.example.demo.entity.Agence;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record VehiculeRequestDto(
        @NotBlank @Size(max = 30) String immatriculation,
        @NotBlank @Size(max = 100) String marque,
        @NotBlank @Size(max = 100) String modele,
        @NotNull CategorieVehicule categorie,
        @NotNull @PositiveOrZero BigDecimal tarifJournalier,
        @NotNull StatutVehicule statut,
        @Positive Long agenceId) {

    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele(modele);
        vehicule.setCategorie(categorie);
        vehicule.setTarifJournalier(tarifJournalier);
        vehicule.setStatut(statut);
        if (agenceId != null) {
            Agence agence = new Agence();
            agence.setIdAgence(agenceId);
            vehicule.setAgence(agence);
        }
        return vehicule;
    }
}
