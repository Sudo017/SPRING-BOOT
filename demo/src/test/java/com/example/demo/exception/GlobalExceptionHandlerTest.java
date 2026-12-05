package com.example.demo.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.demo.dto.VehiculeRequestDto;
import com.example.demo.enums.CategorieVehicule;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.http.converter.HttpMessageNotReadableException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.exc.InvalidFormatException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void reportsAllowedEnumValuesForInvalidRequestBodyValue() {
        InvalidFormatException invalidValue = InvalidFormatException.from(
                null, "Invalid category", "lucia", CategorieVehicule.class);
        invalidValue.prependPath(new JacksonException.Reference(VehiculeRequestDto.class, "categorie"));
        HttpMessageNotReadableException exception =
                new HttpMessageNotReadableException("Unreadable request body", invalidValue, null);

        assertEquals(Map.of("categorie", "Must be one of: CITADINE, BERLINE, SUV, UTILITAIRE."),
                handler.handleUnreadableBody(exception).getBody());
    }
}
