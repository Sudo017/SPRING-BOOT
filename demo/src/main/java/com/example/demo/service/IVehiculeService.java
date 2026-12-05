package com.example.demo.service;

import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.dto.VehiculeResponseDto;
import com.example.demo.dto.VehiculeResumeDto;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDto create(VehiculeRequestDto vehicule);

    VehiculeResponseDto findById(Long id);

    List<Vehicule> findByCategory(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDto> findAll();

    VehiculeResponseDto update(Long id, VehiculeRequestDto vehicule);

    void deleteById(Long id);

    VehiculeResponseDto affecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDto desaffecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDto addVehiculeAndAssignToAgence(VehiculeRequestDto vehicule, Long agenceId);

    void alert();
}
