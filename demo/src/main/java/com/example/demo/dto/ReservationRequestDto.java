package com.example.demo.dto;

import com.example.demo.entity.Client;
import com.example.demo.entity.Reservation;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.StatutReservation;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record ReservationRequestDto(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotNull StatutReservation statut,
        @Positive Long clientId,
        @Positive Long vehiculeId) {

    @AssertTrue(message = "La date de fin ne peut pas être antérieure à la date de début")
    public boolean isDateRangeValid() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }

    public Reservation toEntity() {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut(statut);
        if (clientId != null) {
            Client client = new Client();
            client.setIdClient(clientId);
            reservation.setClient(client);
        }
        if (vehiculeId != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(vehiculeId);
            reservation.setVehicule(vehicule);
        }
        return reservation;
    }
}
