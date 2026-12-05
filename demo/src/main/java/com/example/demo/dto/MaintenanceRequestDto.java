package com.example.demo.dto;

import com.example.demo.entity.Maintenance;
import com.example.demo.entity.Vehicule;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record MaintenanceRequestDto(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotBlank @Size(max = 1000) String description,
        @Positive Long vehiculeId) {

    @AssertTrue(message = "La date de fin ne peut pas être antérieure à la date de début")
    public boolean isDateRangeValid() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }

    public Maintenance toEntity() {
        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(dateDebut);
        maintenance.setDateFin(dateFin);
        maintenance.setDescription(description);
        if (vehiculeId != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(vehiculeId);
            maintenance.setVehicule(vehicule);
        }
        return maintenance;
    }
}
