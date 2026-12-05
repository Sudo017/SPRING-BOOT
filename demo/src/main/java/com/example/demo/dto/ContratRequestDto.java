package com.example.demo.dto;

import com.example.demo.entity.Contrat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ContratRequestDto(
        @NotNull LocalDate dateSignature,
        @NotNull @PositiveOrZero BigDecimal montantTotal,
        boolean valide,
        List<@Valid PaiementRequestDto> paiements) {

    public Contrat toEntity() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(montantTotal);
        contrat.setValide(valide);
        if (paiements != null) {
            paiements.stream().map(PaiementRequestDto::toEntity).forEach(contrat::addPaiement);
        }
        return contrat;
    }
}
