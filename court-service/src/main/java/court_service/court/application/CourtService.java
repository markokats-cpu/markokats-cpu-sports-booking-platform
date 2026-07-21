package court_service.court.application;

import court_service.court.domain.Court;
import court_service.court.repository.CourtRepository;
import court_service.court.web.dto.CourtRequest;
import court_service.court.web.dto.CourtResponse;
import court_service.shared.exception.CourtNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourtService {

    private final CourtRepository courtRepository;

    public CourtService(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    public List<CourtResponse> findAll() {
        return courtRepository.findAllByActiveTrueOrderByNameAsc()
                .stream()
                .map(CourtResponse::from)
                .toList();
    }

    public CourtResponse findById(Long id) {
        Court court = findActiveCourt(id);

        return CourtResponse.from(court);
    }

    @Transactional
    public CourtResponse create(CourtRequest request) {
        Court court = new Court(
                request.name(),
                request.description(),
                request.location(),
                request.sportType(),
                request.priceHour()
        );

        Court savedCourt = courtRepository.save(court);

        return CourtResponse.from(savedCourt);
    }

    @Transactional
    public CourtResponse update(Long id, CourtRequest request) {
        Court court = findActiveCourt(id);

        court.update(
                request.name(),
                request.description(),
                request.location(),
                request.sportType(),
                request.priceHour()
        );

        return CourtResponse.from(court);
    }

    @Transactional
    public void delete(Long id) {
        Court court = findActiveCourt(id);
        court.deactivate();
    }

    private Court findActiveCourt(Long id) {
        return courtRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new CourtNotFoundException(id));
    }
}