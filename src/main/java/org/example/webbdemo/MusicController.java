package org.example.webbdemo;


import jakarta.validation.Valid;
import org.example.webbdemo.dto.CreateMusicDTO;
import org.example.webbdemo.dto.MusicDTO;
import org.example.webbdemo.dto.UpdateMusicDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/music")
public class MusicController {

    private final MusicService service;

    public MusicController(MusicService service) {
        this.service = service;
    }

    @GetMapping
    public String listMusic(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {

        Page<MusicDTO> musicPage = service.findAll(search, PageRequest.of(page, size, Sort.by("title")));

        model.addAttribute("music", musicPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", musicPage.getTotalPages());
        model.addAttribute("search", search);

        return "music/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("musicForm", new CreateMusicDTO());
        model.addAttribute("genres", MusicGenre.values());
        return "music/form";
    }

    @PostMapping("/create")
    public String createMusic(
            @Valid
            @ModelAttribute("musicForm")
            CreateMusicDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("genres", MusicGenre.values());
            return "music/form";
        }
        service.create(dto);
        return "redirect:/music";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        MusicDTO music = service.findById(id);
        model.addAttribute("musicForm", UpdateMusicDTO.from(music));
        model.addAttribute("id", id);
        model.addAttribute("genres", MusicGenre.values());
        return "music/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateMusic(
            @PathVariable Long id,
            @Valid @ModelAttribute("musicForm") UpdateMusicDTO dto,
            BindingResult result,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("id", id);
            model.addAttribute("genres", MusicGenre.values());
            return "music/edit";
        }
        service.update(id, dto);
        return "redirect:/music";
    }

    @GetMapping("/{id}/delete")
    public String deleteMusic(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/music";
    }

    @GetMapping("/{id}")
    public String showMusicDetails(@PathVariable Long id, Model model) {
        MusicDTO music = service.findById(id);
        model.addAttribute("music", music);
        return "music/details";
    }


}
