package com.example.demo.dto;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.demo.enums.CategorieVehicule;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.math.BigDecimal;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class VehiculeRequestDtoTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void acceptsValidVehicleRequest() {
        VehiculeRequestDto request = new VehiculeRequestDto(
                "120TU1001", "Toyota", "Corolla", CategorieVehicule.BERLINE, new BigDecimal("100.00"), 1L);

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void reportsInvalidRequiredFieldsAndValues() {
        VehiculeRequestDto request = new VehiculeRequestDto(
                "invalid", " ", " ", null, BigDecimal.ZERO, null);

        Set<String> fields = validator.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());

        assertFalse(fields.isEmpty());
        assertTrue(fields.containsAll(Set.of(
                "immatriculation", "marque", "modele", "categorie", "tarifJournalier", "agenceId")));
    }
}
