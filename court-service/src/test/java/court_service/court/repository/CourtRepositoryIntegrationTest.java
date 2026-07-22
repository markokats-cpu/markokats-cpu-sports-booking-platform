package court_service.court.repository;

import court_service.court.domain.Court;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest
@Transactional
class CourtRepositoryIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:17-alpine")
                    .withDatabaseName("courts_repository_test")
                    .withUsername("test")
                    .withPassword("test");

    @Autowired
    private CourtRepository courtRepository;

    @Test
    void shouldSaveAndFindActiveCourt() {
        Court court = createCourt(
                "Cancha Integración",
                new BigDecimal("850.00")
        );

        Court savedCourt = courtRepository.saveAndFlush(court);

        Optional<Court> result =
                courtRepository.findByIdAndActiveTrue(savedCourt.getId());

        assertTrue(result.isPresent());
        assertNotNull(savedCourt.getId());
        assertEquals("Cancha Integración", result.get().getName());
        assertEquals(
                new BigDecimal("850.00"),
                result.get().getPriceHour()
        );
        assertTrue(result.get().isActive());
    }

    @Test
    void shouldReturnOnlyActiveCourtsOrderedByName() {
        Court zetaCourt = createCourt(
                "Cancha Zeta",
                new BigDecimal("700.00")
        );

        Court alphaCourt = createCourt(
                "Cancha Alfa",
                new BigDecimal("650.00")
        );

        Court inactiveCourt = createCourt(
                "Cancha Beta",
                new BigDecimal("600.00")
        );

        inactiveCourt.deactivate();

        courtRepository.saveAllAndFlush(
                List.of(zetaCourt, alphaCourt, inactiveCourt)
        );

        List<Court> result =
                courtRepository.findAllByActiveTrueOrderByNameAsc();

        assertEquals(2, result.size());
        assertEquals("Cancha Alfa", result.get(0).getName());
        assertEquals("Cancha Zeta", result.get(1).getName());
        assertTrue(result.stream().allMatch(Court::isActive));
    }

    private Court createCourt(
            String name,
            BigDecimal priceHour
    ) {
        return new Court(
                name,
                "Cancha para prueba de integración",
                "Ixtlahuaca, Estado de México",
                "FUTBOL",
                priceHour
        );
    }
}