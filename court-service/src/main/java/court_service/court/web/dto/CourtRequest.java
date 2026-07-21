package court_service.court.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CourtRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(
                max = 120,
                message = "El nombre no puede superar los 120 caracteres"
        )
        String name,

        @Size(
                max = 500,
                message = "La descripción no puede superar los 500 caracteres"
        )
        String description,

        @NotBlank(message = "La ubicación es obligatoria")
        @Size(
                max = 250,
                message = "La ubicación no puede superar los 250 caracteres"
        )
        String location,

        @NotBlank(message = "El tipo de deporte es obligatorio")
        @Size(
                max = 50,
                message = "El tipo de deporte no puede superar los 50 caracteres"
        )
        String sportType,

        @NotNull(message = "El precio por hora es obligatorio")
        @DecimalMin(
                value = "0.0",
                inclusive = true,
                message = "El precio por hora no puede ser negativo"
        )
        BigDecimal priceHour
) {
}