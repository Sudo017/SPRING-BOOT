package com.example.demo.service;

import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.dto.VehiculeResponseDto;
import com.example.demo.dto.VehiculeResumeDto;
import com.example.demo.dto.NbVehiculesAgenceDto;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDto create(VehiculeRequestDto vehicule);

    VehiculeResponseDto findById(Long id);

    List<VehiculeResumeDto> findByCategory(CategorieVehicule categorie);

    List<VehiculeResumeDto> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDto> findByMarque(String marque);

    List<VehiculeResumeDto> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDto> findByTarifJournalierBetween(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDto> findByModeleContaining(String motCle);

    List<VehiculeResumeDto> findByCategories(List<CategorieVehicule> categories);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<VehiculeResumeDto> findTop3ByTarifJournalier();

    List<VehiculeResumeDto> findByAgenceId(Long agenceId);

    List<VehiculeResumeDto> findWithoutAgence();

    List<VehiculeResumeDto> findByVilleAgence(String ville);

    List<VehiculeResumeDto> findByEquipement(String libelle);

    List<VehiculeResumeDto> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDto> findReservesParClient(Long clientId);

    List<VehiculeResumeDto> findJamaisReserves();

    List<VehiculeResumeDto> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDto> compterParAgence();

    List<VehiculeResumeDto> findAll();

    VehiculeResponseDto update(Long id, VehiculeRequestDto vehicule);

    void deleteById(Long id);

    VehiculeResponseDto affecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDto desaffecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDto addVehiculeAndAssignToAgence(VehiculeRequestDto vehicule, Long agenceId);

    void alert();
}
