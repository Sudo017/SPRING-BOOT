package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.demo.dto.NbVehiculesAgenceDto;
import com.example.demo.entity.Agence;
import com.example.demo.entity.Client;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Maintenance;
import com.example.demo.entity.Reservation;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutReservation;
import com.example.demo.enums.StatutVehicule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:vehicules;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class IVehiculeRepositoryTest {

    @Autowired
    private IVehiculeRepository vehiculeRepository;

    @Autowired
    private IAgenceRepository agenceRepository;

    @Autowired
    private IClientRepository clientRepository;

    @Autowired
    private IReservationRepository reservationRepository;

    @Autowired
    private IMaintenanceRepository maintenanceRepository;

    @Test
    void jpqlSearchesJoinExpectedRelationships() {
        Agence agence = new Agence();
        agence.setNom("Agence Centre");
        agence.setVille("Tunis");
        agenceRepository.saveAndFlush(agence);

        Agence agenceVide = new Agence();
        agenceVide.setNom("Agence Vide");
        agenceVide.setVille("Sousse");
        agenceRepository.saveAndFlush(agenceVide);

        Vehicule reserve = new Vehicule();
        reserve.setImmatriculation("120TU1001");
        reserve.setMarque("Toyota");
        reserve.setModele("Corolla");
        reserve.setCategorie(CategorieVehicule.BERLINE);
        reserve.setTarifJournalier(new BigDecimal("100.00"));
        reserve.setStatut(StatutVehicule.DISPONIBLE);
        agence.addVehicule(reserve);
        Equipement gps = new Equipement();
        gps.setLibelle("GPS");
        reserve.addEquipement(gps);
        vehiculeRepository.saveAndFlush(reserve);

        Vehicule nonAffecte = new Vehicule();
        nonAffecte.setImmatriculation("121TU1002");
        nonAffecte.setMarque("Honda");
        nonAffecte.setModele("Civic");
        nonAffecte.setCategorie(CategorieVehicule.BERLINE);
        nonAffecte.setTarifJournalier(new BigDecimal("80.00"));
        nonAffecte.setStatut(StatutVehicule.DISPONIBLE);
        vehiculeRepository.saveAndFlush(nonAffecte);

        Client client = new Client();
        client.setNom("Client");
        client.setEmail("client@example.com");
        clientRepository.saveAndFlush(client);

        Reservation reservation = new Reservation();
        reservation.setDateDebut(LocalDate.of(2026, 12, 1));
        reservation.setDateFin(LocalDate.of(2026, 12, 10));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setClient(client);
        reservation.setVehicule(reserve);
        reservationRepository.saveAndFlush(reservation);

        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(LocalDate.of(2026, 12, 3));
        maintenance.setDateFin(LocalDate.of(2026, 12, 5));
        maintenance.setDescription("Inspection");
        maintenance.setVehicule(reserve);
        maintenanceRepository.saveAndFlush(maintenance);

        assertEquals(List.of(reserve), vehiculeRepository.findByVilleAgence("Tunis"));
        assertEquals(List.of(reserve), vehiculeRepository.findByEquipement("GPS"));
        assertEquals(List.of(reserve), vehiculeRepository.findAvecAuMoinsNEquipements(1));
        assertEquals(List.of(reserve), vehiculeRepository.findReservesParClient(client.getIdClient()));
        assertTrue(vehiculeRepository.findJamaisReserves().contains(nonAffecte));
        assertEquals(List.of(reserve), vehiculeRepository.findEnMaintenanceLe(LocalDate.of(2026, 12, 4)));
        assertTrue(vehiculeRepository.findByIdAvecEquipements(reserve.getIdVehicule())
                .orElseThrow().getEquipements().stream().anyMatch(e -> e.getLibelle().equals("GPS")));
        assertTrue(vehiculeRepository.findByIdAvecEquipements(nonAffecte.getIdVehicule())
                .orElseThrow().getAgence() == null);

        List<NbVehiculesAgenceDto> counts = vehiculeRepository.compterParAgence();
        assertTrue(counts.contains(new NbVehiculesAgenceDto("Agence Centre", 1L)));
        assertTrue(counts.contains(new NbVehiculesAgenceDto("Agence Vide", 0L)));

        assertEquals(List.of(reserve), vehiculeRepository.findByMarque("Toyota"));
        List<Vehicule> parCategorieEtStatut =
                vehiculeRepository.findByCategorieAndStatut(CategorieVehicule.BERLINE, StatutVehicule.DISPONIBLE);
        assertEquals(2, parCategorieEtStatut.size());
        assertTrue(parCategorieEtStatut.containsAll(List.of(reserve, nonAffecte)));
        assertEquals(List.of(nonAffecte, reserve),
                vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(
                        new BigDecimal("50.00"), new BigDecimal("150.00")));
        assertEquals(List.of(reserve), vehiculeRepository.findByModeleContainingIgnoreCase("ROLL"));
        List<Vehicule> parCategories = vehiculeRepository.findByCategorieIn(List.of(CategorieVehicule.BERLINE));
        assertEquals(2, parCategories.size());
        assertTrue(parCategories.containsAll(List.of(reserve, nonAffecte)));
        assertTrue(vehiculeRepository.existsByImmatriculation("120TU1001"));
        assertEquals(2L, vehiculeRepository.countByStatut(StatutVehicule.DISPONIBLE));
        assertEquals(2, vehiculeRepository.findTop3ByOrderByTarifJournalierAsc().size());
        assertEquals(List.of(reserve), vehiculeRepository.findByAgence_IdAgence(agence.getIdAgence()));
        assertEquals(List.of(nonAffecte), vehiculeRepository.findByAgenceIsNull());
    }
}
