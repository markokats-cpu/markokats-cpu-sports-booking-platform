package court_service.court.application;

import court_service.court.domain.Court;
import court_service.court.repository.CourtRepository;
import court_service.court.web.dto.CourtRequest;
import court_service.court.web.dto.CourtResponse;
import court_service.shared.exception.CourtNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourtServiceTest {

    @Mock
    private CourtRepository courtRepository;

    @InjectMocks
    private CourtService courtService;

    @Test
    void shouldReturnAllActiveCourts() {
        Court firstCourt = createCourt(
                "Cancha Central",
                new BigDecimal("700.00")
        );

        Court secondCourt = createCourt(
                "Cancha Norte",
                new BigDecimal("650.00")
        );

        when(courtRepository.findAllByActiveTrueOrderByNameAsc())
                .thenReturn(List.of(firstCourt, secondCourt));

        List<CourtResponse> result = courtService.findAll();

        assertEquals(2, result.size());
        assertEquals("Cancha Central", result.get(0).name());
        assertEquals("Cancha Norte", result.get(1).name());

        verify(courtRepository)
                .findAllByActiveTrueOrderByNameAsc();
    }

    @Test
    void shouldReturnCourtById() {
        Court court = createCourt(
                "Cancha Patada Inicial",
                new BigDecimal("650.00")
        );

        when(courtRepository.findByIdAndActiveTrue(1L))
                .thenReturn(Optional.of(court));

        CourtResponse result = courtService.findById(1L);

        assertEquals("Cancha Patada Inicial", result.name());
        assertEquals(
                new BigDecimal("650.00"),
                result.priceHour()
        );
        assertTrue(result.active());

        verify(courtRepository)
                .findByIdAndActiveTrue(1L);
    }

    @Test
    void shouldThrowExceptionWhenCourtDoesNotExist() {
        when(courtRepository.findByIdAndActiveTrue(999L))
                .thenReturn(Optional.empty());

        CourtNotFoundException exception = assertThrows(
                CourtNotFoundException.class,
                () -> courtService.findById(999L)
        );

        assertEquals(
                "No se encontró la cancha con id 999",
                exception.getMessage()
        );

        verify(courtRepository)
                .findByIdAndActiveTrue(999L);
    }

    @Test
    void shouldCreateCourt() {
        CourtRequest request = new CourtRequest(
                "Cancha Nueva",
                "Cancha techada",
                "Ixtlahuaca, Estado de México",
                "FUTBOL",
                new BigDecimal("800.00")
        );

        when(courtRepository.save(any(Court.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CourtResponse result = courtService.create(request);

        assertEquals("Cancha Nueva", result.name());
        assertEquals("Cancha techada", result.description());
        assertEquals("FUTBOL", result.sportType());
        assertEquals(
                new BigDecimal("800.00"),
                result.priceHour()
        );
        assertTrue(result.active());

        ArgumentCaptor<Court> captor =
                ArgumentCaptor.forClass(Court.class);

        verify(courtRepository).save(captor.capture());

        Court savedCourt = captor.getValue();

        assertEquals("Cancha Nueva", savedCourt.getName());
        assertEquals(
                "Ixtlahuaca, Estado de México",
                savedCourt.getLocation()
        );
    }

    @Test
    void shouldUpdateCourt() {
        Court existingCourt = createCourt(
                "Cancha Anterior",
                new BigDecimal("500.00")
        );

        CourtRequest request = new CourtRequest(
                "Cancha Renovada",
                "Cancha con iluminación LED",
                "Ixtlahuaca, Estado de México",
                "FUTBOL_RAPIDO",
                new BigDecimal("750.00")
        );

        when(courtRepository.findByIdAndActiveTrue(1L))
                .thenReturn(Optional.of(existingCourt));

        CourtResponse result = courtService.update(1L, request);

        assertEquals("Cancha Renovada", result.name());
        assertEquals("FUTBOL_RAPIDO", result.sportType());
        assertEquals(
                new BigDecimal("750.00"),
                result.priceHour()
        );

        verify(courtRepository)
                .findByIdAndActiveTrue(1L);

        verify(courtRepository, never())
                .save(any(Court.class));
    }

    @Test
    void shouldDeactivateCourt() {
        Court existingCourt = createCourt(
                "Cancha Central",
                new BigDecimal("700.00")
        );

        when(courtRepository.findByIdAndActiveTrue(1L))
                .thenReturn(Optional.of(existingCourt));

        courtService.delete(1L);

        assertFalse(existingCourt.isActive());

        verify(courtRepository)
                .findByIdAndActiveTrue(1L);

        verify(courtRepository, never())
                .delete(any(Court.class));
    }

    private Court createCourt(
            String name,
            BigDecimal priceHour
    ) {
        return new Court(
                name,
                "Cancha para pruebas",
                "Ixtlahuaca, Estado de México",
                "FUTBOL",
                priceHour
        );
    }
}