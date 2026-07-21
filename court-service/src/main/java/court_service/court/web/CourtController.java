package court_service.court.web;

import court_service.court.application.CourtService;
import court_service.court.web.dto.CourtRequest;
import court_service.court.web.dto.CourtResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Courts",
        description = "Operaciones para administrar canchas deportivas"
)
@RestController
@RequestMapping("/api/v1/courts")
public class CourtController {

    private final CourtService courtService;

    public CourtController(CourtService courtService) {
        this.courtService = courtService;
    }

    @Operation(
            summary = "Consultar canchas",
            description = "Devuelve todas las canchas activas"
    )
    @GetMapping
    public List<CourtResponse> findAll() {
        return courtService.findAll();
    }

    @Operation(
            summary = "Consultar canchas por ID",
            description = "Devuelve una cancha activa mediante su identificador"
    )
    @GetMapping("/{id}")
    public CourtResponse findById(@PathVariable Long id) {
        return courtService.findById(id);
    }
    @Operation(
            summary = "Registrar cancha",
            description = "Registra una nueva cancha deportiva"
    )
    @PostMapping
    public ResponseEntity<CourtResponse> create(
            @Valid @RequestBody CourtRequest request
    ) {
        CourtResponse response = courtService.create(request);

        URI location = URI.create(
                "/api/v1/courts/" + response.id()
        );

        return ResponseEntity
                .created(location)
                .body(response);
    }
    @Operation(
            summary = "Actualizar cancha",
            description = "Actualiza la información de una cancha activa"
    )
    @PutMapping("/{id}")
    public CourtResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CourtRequest request
    ) {
        return courtService.update(id, request);
    }
    @Operation(
            summary = "Desactivar cancha",
            description = "Realiza la eliminación lógica de una cancha"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        courtService.delete(id);

        return ResponseEntity.noContent().build();
    }
}