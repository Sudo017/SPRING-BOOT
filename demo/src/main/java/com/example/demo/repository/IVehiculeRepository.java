package com.example.demo.repository;

import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max);
}
