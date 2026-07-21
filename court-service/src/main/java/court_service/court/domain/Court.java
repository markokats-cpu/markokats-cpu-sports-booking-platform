package court_service.court.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "courts")
public class Court {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false, length = 250)
    private String location;

    @Column(name = "sport_type", nullable = false, length = 50)
    private String sportType;

    @Column(name = "price_hour", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceHour;

    @Column(nullable = false)
    private boolean active;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected Court() {
        // Constructor requerido por JPA.
    }

    public Court(
            String name,
            String description,
            String location,
            String sportType,
            BigDecimal priceHour
    ) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.sportType = sportType;
        this.priceHour = priceHour;
        this.active = true;
    }

    @PrePersist
    void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void preUpdate() {
        this.updatedAt = Instant.now();
    }

    public void update(
            String name,
            String description,
            String location,
            String sportType,
            BigDecimal priceHour
    ) {
        this.name = name;
        this.description = description;
        this.location = location;
        this.sportType = sportType;
        this.priceHour = priceHour;
    }

    public void deactivate() {
        this.active = false;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getSportType() {
        return sportType;
    }

    public BigDecimal getPriceHour() {
        return priceHour;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}