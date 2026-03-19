package org.example.webbdemo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.webbdemo.MusicGenre;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MusicDTO {

    private long id;
    private String title;
    private String artist;
    private String description;
    private MusicGenre genre;
    private int durationInMinutes;
    private LocalDate releaseDate;

}
