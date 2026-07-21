package court_service.court.web;

import court_service.court.application.CourtService;
import court_service.court.web.dto.CourtResponse;
import court_service.shared.exception.CourtNotFoundException;
import court_service.shared.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CourtController.class)
@Import(GlobalExceptionHandler.class)
class CourtControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CourtService courtService;

    @Test
    void shouldReturnAllCourts() throws Exception {
        CourtResponse court = createCourtResponse(
                1L,
                "Cancha Central",
                "700.00"
        );

        when(courtService.findAll())
                .thenReturn(List.of(court));

        mockMvc.perform(
                        get("/api/v1/courts")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Cancha Central"))
                .andExpect(jsonPath("$[0].sportType")
                        .value("FUTBOL"))
                .andExpect(jsonPath("$[0].priceHour")
                        .value(700.00))
                .andExpect(jsonPath("$[0].active")
                        .value(true));

        verify(courtService).findAll();
    }

    @Test
    void shouldReturnCourtById() throws Exception {
        CourtResponse court = createCourtResponse(
                1L,
                "Cancha Patada Inicial",
                "650.00"
        );

        when(courtService.findById(1L))
                .thenReturn(court);

        mockMvc.perform(
                        get("/api/v1/courts/{id}", 1L)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name")
                        .value("Cancha Patada Inicial"))
                .andExpect(jsonPath("$.priceHour")
                        .value(650.00));

        verify(courtService).findById(1L);
    }

    @Test
    void shouldCreateCourt() throws Exception {
        CourtResponse response = createCourtResponse(
                1L,
                "Cancha Nueva",
                "800.00"
        );

        when(courtService.create(any()))
                .thenReturn(response);

        String requestBody = """
                {
                  "name": "Cancha Nueva",
                  "description": "Cancha techada",
                  "location": "Ixtlahuaca, Estado de México",
                  "sportType": "FUTBOL",
                  "priceHour": 800.00
                }
                """;

        mockMvc.perform(
                        post("/api/v1/courts")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(requestBody)
                )
                .andExpect(status().isCreated())
                .andExpect(header().string(
                        "Location",
                        "/api/v1/courts/1"
                ))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name")
                        .value("Cancha Nueva"))
                .andExpect(jsonPath("$.priceHour")
                        .value(800.00));

        verify(courtService).create(any());
    }

    @Test
    void shouldReturnBadRequestWhenBodyIsInvalid() throws Exception {
        String invalidBody = """
                {
                  "name": "",
                  "description": "Prueba inválida",
                  "location": "",
                  "sportType": "",
                  "priceHour": -50
                }
                """;

        mockMvc.perform(
                        post("/api/v1/courts")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidBody)
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title")
                        .value("Error de validación"))
                .andExpect(jsonPath("$.status")
                        .value(400))
                .andExpect(jsonPath("$.errors.name")
                        .value("El nombre es obligatorio"))
                .andExpect(jsonPath("$.errors.location")
                        .value("La ubicación es obligatoria"))
                .andExpect(jsonPath("$.errors.sportType")
                        .value("El tipo de deporte es obligatorio"))
                .andExpect(jsonPath("$.errors.priceHour")
                        .value(
                                "El precio por hora no puede ser negativo"
                        ));

        verifyNoInteractions(courtService);
    }

    @Test
    void shouldReturnNotFoundWhenCourtDoesNotExist() throws Exception {
        when(courtService.findById(999L))
                .thenThrow(new CourtNotFoundException(999L));

        mockMvc.perform(
                        get("/api/v1/courts/{id}", 999L)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title")
                        .value("Cancha no encontrada"))
                .andExpect(jsonPath("$.status")
                        .value(404))
                .andExpect(jsonPath("$.detail")
                        .value(
                                "No se encontró la cancha con id 999"
                        ));

        verify(courtService).findById(999L);
    }

    @Test
    void shouldDeleteCourt() throws Exception {
        doNothing()
                .when(courtService)
                .delete(1L);

        mockMvc.perform(
                        delete("/api/v1/courts/{id}", 1L)
                )
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(courtService).delete(1L);
    }

    private CourtResponse createCourtResponse(
            Long id,
            String name,
            String price
    ) {
        Instant now = Instant.parse(
                "2026-07-21T12:00:00Z"
        );

        return new CourtResponse(
                id,
                name,
                "Cancha para pruebas",
                "Ixtlahuaca, Estado de México",
                "FUTBOL",
                new BigDecimal(price),
                true,
                now,
                now
        );
    }
}