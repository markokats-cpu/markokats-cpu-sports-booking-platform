package court_service.court.repository;

import court_service.court.domain.Court;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourtRepository extends JpaRepository<Court, Long> {

    List<Court> findAllByActiveTrueOrderByNameAsc();

    Optional<Court> findByIdAndActiveTrue(Long id);
}