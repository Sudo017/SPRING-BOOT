package com.example.demo.repository;

import com.example.demo.entity.Reservation;
import com.example.demo.entity.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT res from Reservation res where res.dateDebut < :d ")
    List<Reservation> afficherReservationParDate(@Param("d")LocalDate date);

    @Query("SELECT DISTINCT v FROM Reservation r JOIN r.client c JOIN r.vehicule v WHERE c.email = :email")
    List<Vehicule> findVehiculesReservedByClientEmail(@Param("email") String email);
}
