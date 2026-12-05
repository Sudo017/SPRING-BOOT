package com.example.demo.service.implementation;

import com.example.demo.dto.NbVehiculesAgenceDto;
import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.dto.VehiculeResponseDto;
import com.example.demo.dto.VehiculeResumeDto;
import com.example.demo.entity.Agence;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.exception.BusinessRuleException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.IAgenceRepository;
import com.example.demo.repository.IEquipementRepository;
import com.example.demo.repository.IVehiculeRepository;
import com.example.demo.service.IVehiculeService;
import com.example.demo.mapper.VehiculeMapper;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(VehiculeServiceImpl.class);

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeServiceImpl(IVehiculeRepository vehiculeRepository, IEquipementRepository equipementRepository,
            IAgenceRepository agenceRepository, VehiculeMapper vehiculeMapper) {
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
        this.agenceRepository = agenceRepository;
        this.vehiculeMapper = vehiculeMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDto findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByCategory(CategorieVehicule categorie) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorie(categorie));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByTarifJournalierBetween(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByModeleContaining(String motCle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    public boolean existsByImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findTop3ByTarifJournalier() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByAgenceId(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findWithoutAgence() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDto> compterParAgence() {
        return vehiculeRepository.compterParAgence();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDto> findAll() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAll());
    }

    @Override
    public VehiculeResponseDto create(VehiculeRequestDto vehicule) {
        return creerAvecAgence(vehicule, vehicule.agenceId());
    }

    @Override
    public VehiculeResponseDto update(Long id, VehiculeRequestDto vehicule) {
        Vehicule existant = chargerVehicule(id);
        valider(vehicule);
        existant.setImmatriculation(vehicule.immatriculation());
        existant.setMarque(vehicule.marque());
        existant.setModele(vehicule.modele());
        existant.setCategorie(vehicule.categorie());
        existant.setTarifJournalier(vehicule.tarifJournalier());
        existant.setAgence(chargerAgence(vehicule.agenceId()));
        return vehiculeMapper.toDto(vehiculeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    private void valider(VehiculeRequestDto vehicule) {
        if (vehicule.tarifJournalier() != null && vehicule.tarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
    }

    @Override
    public VehiculeResponseDto affecterEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = chargerVehicule(vehiculeId);
        Equipement equipement = chargerEquipement(equipementId);
        if (vehicule.getEquipements().contains(equipement)) {
            throw new BusinessRuleException("L'équipement " + equipementId + " est déjà affecté au véhicule " + vehiculeId);
        }
        vehicule.addEquipement(equipement);
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public VehiculeResponseDto desaffecterEquipement(Long vehiculeId, Long equipementId) {
        Vehicule vehicule = chargerVehicule(vehiculeId);
        Equipement equipement = chargerEquipement(equipementId);
        if (!vehicule.getEquipements().contains(equipement)) {
            throw new BusinessRuleException("L'équipement " + equipementId + " n'est pas affecté au véhicule " + vehiculeId);
        }
        vehicule.removeEquipement(equipement);
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public VehiculeResponseDto addVehiculeAndAssignToAgence(VehiculeRequestDto vehicule, Long agenceId) {
        return creerAvecAgence(vehicule, agenceId);
    }

    private VehiculeResponseDto creerAvecAgence(VehiculeRequestDto source, Long agenceId) {
        if (vehiculeRepository.existsByImmatriculation(source.immatriculation())) {
            throw new BusinessRuleException("L'immatriculation " + source.immatriculation() + " est déjà utilisée");
        }
        Vehicule vehicule = vehiculeMapper.toEntity(source);
        valider(source);
        chargerAgence(agenceId).addVehicule(vehicule);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    private Vehicule chargerVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private Agence chargerAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    private Equipement chargerEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    @Scheduled(fixedDelay = 60000)
    public void alert() {
        LOGGER.info("Vehicle service scheduled alert");
    }
}
