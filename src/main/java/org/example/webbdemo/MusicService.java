package org.example.webbdemo;

import org.example.webbdemo.dto.CreateMusicDTO;
import org.example.webbdemo.dto.MusicDTO;
import org.example.webbdemo.dto.UpdateMusicDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class MusicService {

    private final MusicRepository repo;
    private final MusicMapper mapper;


    public MusicService(MusicRepository repo, MusicMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public Page<MusicDTO> findAll(String search, Pageable pageable) {
        Page<MusicEntity> entities;
        if (search == null || search.isBlank()) {
            entities = repo.findAll(pageable);
        } else {
            entities = repo.findByTitleContainingIgnoreCase(search, pageable);
        }
        return entities.map(mapper::toDTO);
    }

    public MusicDTO findById(Long id) {
        MusicEntity entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Music with id " + id + " not found"));
        return mapper.toDTO(entity);
    }

    @Transactional
    public void create(CreateMusicDTO dto) {
        MusicEntity entity = mapper.toEntity(dto);
        repo.save(entity);
    }

    @Transactional
    public void update(Long id, UpdateMusicDTO dto) {
        MusicEntity entity = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Music with id " + id + " not found"));
        mapper.updateEntityFromDTO(dto, entity);
        repo.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("The song you are looking for, with id '" + id + "' does not exist");

        repo.deleteById(id);
    }

}
