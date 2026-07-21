package court_service.court.web;

import court_service.court.application.CourtService;
import court_service.court.web.dto.CourtRequest;
import court_service.court.web.dto.CourtResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courts")
public class CourtController {

    private final CourtService courtService;

    public CourtController(CourtService courtService) {
        this.courtService = courtService;
    }

    @GetMapping
    public List<CourtResponse> findAll() {
        return courtService.findAll();
    }

    @GetMapping("/{id}")
    public CourtResponse findById(@PathVariable Long id) {
        return courtService.findById(id);
    }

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

    @PutMapping("/{id}")
    public CourtResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CourtRequest request
    ) {
        return courtService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        courtService.delete(id);

        return ResponseEntity.noContent().build();
    }
}