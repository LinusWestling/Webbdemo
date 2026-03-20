CREATE TABLE music_entity (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    artist VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    genre VARCHAR(255),
    duration_in_minutes INTEGER NOT NULL,
    release_date DATE NOT NULL
);