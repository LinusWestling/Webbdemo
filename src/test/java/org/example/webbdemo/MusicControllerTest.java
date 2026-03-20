package org.example.webbdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MusicController.class)
class MusicControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private MusicService service;

    @Test
    void listMusic_ShouldReturnListOfMusic() throws Exception {
        when(service.findAll(any(), any())).thenReturn(Page.empty());

        mockMvc.perform(get("/music"))
                .andExpect(status().isOk())
                .andExpect(view().name("music/list"))
                .andExpect(model().attributeExists("music"));
    }

    @Test
    void showCreateForm_ShouldReturnFormView() throws Exception {
        mockMvc.perform(get("/music/create"))
                .andExpect(status().isOk())
                .andExpect(view().name("music/form"))
                .andExpect(model().attributeExists("musicForm"));
    }

}
