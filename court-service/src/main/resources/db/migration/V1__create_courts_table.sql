CREATE TABLE courts
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(120) NOT NULL,
    description VARCHAR(500),
    location    VARCHAR(250) NOT NULL,
    sport_type  VARCHAR(50) NOT NULL,
    price_hour  NUMERIC(10, 2) NOT NULL,
    active      BOOLEAN NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_court_price_hour
        CHECK (price_hour >= 0)
);

CREATE INDEX idx_courts_sport_type
    ON courts (sport_type);

CREATE INDEX idx_courts_active
    ON courts (active);
