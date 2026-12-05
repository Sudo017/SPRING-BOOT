package com.example.demo.dto;

import com.example.demo.enums.CategorieVehicule;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record VehiculeRequestDto(
        @NotBlank(message = "L'immatriculation est obligatoire")
        @Pattern(regexp = "^[0-9]{1,4}TU[0-9]{1,4}$", message = "L'immatriculation doit respecter le format 120TU1001")
        String immatriculation,
        @NotBlank(message = "La marque est obligatoire") @Size(max = 30, message = "La marque ne peut pas dépasser 30 caractères")
        String marque,
        @NotBlank(message = "Le modèle est obligatoire") @Size(max = 30, message = "Le modèle ne peut pas dépasser 30 caractères")
        String modele,
        @NotNull CategorieVehicule categorie,
        @NotNull(message = "Le tarif journalier est obligatoire")
        @Positive(message = "Le tarif journalier doit être strictement positif")
        BigDecimal tarifJournalier,
        @NotNull(message = "L'identifiant de l'agence est obligatoire")
        @Positive(message = "L'identifiant de l'agence doit être positif")
        Long agenceId) {
}
