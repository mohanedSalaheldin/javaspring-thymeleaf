package com.learnig.sticky_notes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import com.learnig.sticky_notes.model.dto.AddNoteDto;
import com.learnig.sticky_notes.model.dto.NoteDto;
import com.learnig.sticky_notes.service.NoteService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/note")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService service;

    @PostMapping("/add/{id}")
    public String addNote(Model model, AddNoteDto dto, @PathVariable("id") Long id) {
        service.addNote(dto, id);
        return "redirect:/sticky-note/" + id;
    }

    @PostMapping("/delete/{id}")
    public String deleteNote(@PathVariable("id") Long id,
            @RequestHeader(value = "Referer", required = false) String referer) {
        service.delete(id);
        return "redirect:" + (referer != null ? referer : "/");
    }
}
