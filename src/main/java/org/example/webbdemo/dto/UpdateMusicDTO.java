package org.example.webbdemo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.webbdemo.MusicGenre;
import tools.jackson.databind.util.ExceptionUtil;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UpdateMusicDTO {
    @NotBlank(message = "The song needs a name")
    @Size(min = 2, max = 100)
    private String title;

    @NotBlank(message = "Someone has to have made the song")
    @Size(min = 3, max = 100)
    private String artist;

    @NotBlank(message = "You need a description for some reason")
    private String description;

    private MusicGenre genre;

    @Min(value = 1, message = "The duration of a song can not be 0...")
    private int durationInMinutes;

    @NotNull(message = "I want to know when it was released")
    private LocalDate releaseDate;

    public static UpdateMusicDTO from(MusicDTO existing) {
        return new UpdateMusicDTO(
                existing.getTitle(),
                existing.getArtist(),
                existing.getDescription(),
                existing.getGenre(),
                existing.getDurationInMinutes(),
                existing.getReleaseDate()
        );
    }

}
