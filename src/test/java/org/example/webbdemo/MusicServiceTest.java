package org.example.webbdemo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MusicServiceTest {
    @Mock
    private MusicRepository repo;
    @Spy
    private MusicMapper map;
    @InjectMocks
    private MusicService service;

    @Test
    void findById_ReturnsMusicEntity_WhenMusicExist() {
        MusicEntity entity = new MusicEntity();
        entity.setId(1L);
        entity.setTitle("Some generic song Title");
        when(repo.findById(1L)).thenReturn(Optional.of(entity));

        var result = service.findById(1L);

        assertNotNull(result);
        assertEquals("Some generic song Title", result.getTitle());
        verify(repo, times(1)).findById(1L);
    }

    @Test
    void findById_ReturnsThrowsException_WhenMusicDoesNotExist() {

        when(repo.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }
}
