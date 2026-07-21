package court_service.shared.exception;

public class CourtNotFoundException extends RuntimeException {

    public CourtNotFoundException(Long id) {
        super("No se encontró la cancha con id " + id);
    }
}