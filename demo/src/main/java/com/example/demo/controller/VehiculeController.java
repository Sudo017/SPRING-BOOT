package com.example.demo.controller;

import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.dto.VehiculeResponseDto;
import com.example.demo.dto.VehiculeResumeDto;
import com.example.demo.dto.NbVehiculesAgenceDto;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    public List<VehiculeResumeDto> getAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDto getVehicule(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping("/categorie/{categorie}")
    public List<VehiculeResumeDto> getVehiculesByCategory(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategory(categorie);
    }

    @GetMapping("/categorie/{categorie}/tarif")
    public List<VehiculeResumeDto> getVehiculesByCategoryAndPriceRange(
            @PathVariable CategorieVehicule categorie,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return vehiculeService.findByCategorieAndTarifJournalier(categorie, min, max);
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDto> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDto> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie, @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDto> findByTarifRange(
            @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifJournalierBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDto> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDto> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/count")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDto> getThreeCheapest() {
        return vehiculeService.findTop3ByTarifJournalier();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDto> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDto> findWithoutAgence() {
        return vehiculeService.findWithoutAgence();
    }

    @GetMapping("/recherche/ville/{ville}")
    public List<VehiculeResumeDto> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @GetMapping("/recherche/equipement/{libelle}")
    public List<VehiculeResumeDto> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @GetMapping("/recherche/equipements/minimum/{n}")
    public List<VehiculeResumeDto> findWithAtLeastNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/recherche/reserves-client/{clientId}")
    public List<VehiculeResumeDto> findReservedByClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @GetMapping("/recherche/jamais-reserves")
    public List<VehiculeResumeDto> findNeverReserved() {
        return vehiculeService.findJamaisReserves();
    }

    @GetMapping("/recherche/maintenance/{date}")
    public List<VehiculeResumeDto> findInMaintenanceOn(@PathVariable LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @GetMapping("/recherche/compter-par-agence")
    public List<NbVehiculesAgenceDto> countVehiclesByAgency() {
        return vehiculeService.compterParAgence();
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDto> add(@Valid @RequestBody VehiculeRequestDto vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(vehicule));
    }

    @PutMapping("/{id}")
    public VehiculeResponseDto update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDto vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Affecte un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté, véhicule renvoyé avec ses équipements"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @PostMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDto affecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.affecterEquipement(id, equipementId);
    }

    @Operation(summary = "Retire un équipement d'un véhicule (l'équipement n'est pas supprimé)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDto desaffecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Crée un véhicule et l'affecte à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable")
    })
    @PostMapping("/agence/{agenceId}")
    public ResponseEntity<VehiculeResponseDto> addVehiculeAndAssignToAgence(@PathVariable Long agenceId,
            @Valid @RequestBody VehiculeRequestDto vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.addVehiculeAndAssignToAgence(vehicule, agenceId));
    }
}
