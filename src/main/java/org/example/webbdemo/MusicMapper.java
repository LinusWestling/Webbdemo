package org.example.webbdemo;

import org.example.webbdemo.dto.CreateMusicDTO;
import org.example.webbdemo.dto.MusicDTO;
import org.example.webbdemo.dto.UpdateMusicDTO;
import org.springframework.stereotype.Component;

@Component
public class MusicMapper {

    public MusicDTO toDTO(MusicEntity entity) {
        if (entity == null) return null;
        return new MusicDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getArtist(),
                entity.getDescription(),
                entity.getGenre(),
                entity.getDurationInMinutes(),
                entity.getReleaseDate()
        );
    }

    public MusicEntity toEntity(CreateMusicDTO dto) {
        if (dto == null)
            return null;

        MusicEntity music = new MusicEntity();

        music.setTitle(dto.getTitle());
        music.setArtist(dto.getArtist());
        music.setDescription(dto.getDescription());
        music.setGenre(dto.getGenre());
        music.setDurationInMinutes(dto.getDurationInMinutes());
        music.setReleaseDate(dto.getReleaseDate());
        return music;
    }

    public void updateEntityFromDTO(UpdateMusicDTO dto, MusicEntity music){
        if (dto == null || music == null)
            return;

        music.setTitle(dto.getTitle());
        music.setArtist(dto.getArtist());
        music.setDescription(dto.getDescription());
        music.setGenre(dto.getGenre());
        music.setDurationInMinutes(dto.getDurationInMinutes());
        music.setReleaseDate(dto.getReleaseDate());
    }
}
