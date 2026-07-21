package court_service.court.web.dto;

import court_service.court.domain.Court;

import java.math.BigDecimal;
import java.time.Instant;

public record CourtResponse(
        Long id,
        String name,
        String description,
        String location,
        String sportType,
        BigDecimal priceHour,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {

    public static CourtResponse from(Court court) {
        return new CourtResponse(
                court.getId(),
                court.getName(),
                court.getDescription(),
                court.getLocation(),
                court.getSportType(),
                court.getPriceHour(),
                court.isActive(),
                court.getCreatedAt(),
                court.getUpdatedAt()
        );
    }
}