package com.example.demo.service;

import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule create(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findByCategory(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule affecterEquipement(Long vehiculeId, Long equipementId);

    Vehicule desaffecterEquipement(Long vehiculeId, Long equipementId);

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);

    void alert();
}
