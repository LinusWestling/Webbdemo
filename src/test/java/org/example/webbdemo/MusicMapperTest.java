package org.example.webbdemo;

import org.example.webbdemo.dto.CreateMusicDTO;
import org.example.webbdemo.dto.MusicDTO;
import org.example.webbdemo.dto.UpdateMusicDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.example.webbdemo.MusicGenre.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class MusicMapperTest {

    private final MusicMapper mapper = new MusicMapper();

        /*
        title;
        artist;
        description;
        durationInMinutes;
        releaseDate;
         */

    @Test
    void shouldCreateDTOtoEntity() {

        CreateMusicDTO dto = new CreateMusicDTO();
        dto.setTitle("Not sure");
        dto.setArtist("Confusious");
        dto.setDescription("Some generic text?");
        dto.setDurationInMinutes(10);
        dto.setReleaseDate(LocalDate.now());

        MusicEntity entity = mapper.toEntity(dto);


        assertThat(entity)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(dto);

        /*
        assertEquals(dto.getTitle(), entity.getTitle());
        assertEquals(dto.getArtist(), entity.getArtist());
        assertEquals(dto.getDescription(), entity.getDescription());
        assertEquals(dto.getDurationInMinutes(), entity.getDurationInMinutes());
        assertEquals(dto.getReleaseDate(), entity.getReleaseDate());
         */
        assertNull(entity.getId());
    }

    @Test
    void shouldCreateDTOFromEntity() {
        MusicEntity entity = new MusicEntity(
                1L,
                "Title",
                "Artist",
                "Descirption",
                POP,
                10,
                LocalDate.now());
        MusicDTO dto = mapper.toDTO(entity);

        assertThat(entity)
                .usingRecursiveComparison()
                .isEqualTo(dto);

        /*
            assertEquals(dto.getId(), entity.getId());
            assertEquals(dto.getTitle(), entity.getTitle());
            assertEquals(dto.getArtist(), entity.getArtist());
            assertEquals(dto.getDescription(), entity.getDescription());
            assertEquals(dto.getGenre(), entity.getGenre());
            assertEquals(dto.getDurationInMinutes(), entity.getDurationInMinutes());
            assertEquals(dto.getReleaseDate(), entity.getReleaseDate());
         */

    }

    @Test
    void shouldUpdateEntityFromDTO() {

        MusicEntity entity = new MusicEntity(
                1L,
                "Title",
                "Artist",
                "Descirption",
                POP,
                10,
                LocalDate.now());

        UpdateMusicDTO dto = new UpdateMusicDTO();
        dto.setTitle("Title2");
        dto.setArtist("Artist2");
        dto.setDescription("Description2");
        dto.setGenre(ROCK);
        dto.setDurationInMinutes(20);
        dto.setReleaseDate(LocalDate.now().minusDays(1));

        mapper.updateEntityFromDTO(dto, entity);

        assertThat(entity)
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(dto);
    }
}
