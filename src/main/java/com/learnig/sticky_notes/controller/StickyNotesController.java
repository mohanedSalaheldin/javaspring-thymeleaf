package com.learnig.sticky_notes.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.learnig.sticky_notes.model.dto.AddStickyNoteDto;
import com.learnig.sticky_notes.model.dto.NoteDto;
import com.learnig.sticky_notes.model.dto.StickyNoteDto;
import com.learnig.sticky_notes.model.dto.UpdateStickyNoteDto;
import com.learnig.sticky_notes.model.entity.StickyNote;
import com.learnig.sticky_notes.service.NoteService;
import com.learnig.sticky_notes.service.StickyNotesService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class StickyNotesController {

    private final StickyNotesService service;
    private final NoteService noteService;

    @GetMapping("")
    public String home(Model model) {
        List<StickyNoteDto> notes = this.service.getAllNotes();
        model.addAttribute("notes", notes);
        return "home";
    }

    @GetMapping("my-notes")
    public String myNotes() {
        return "my-notes";
    }

    @GetMapping("sticky-note/{id}")
    public String stickyNote(@PathVariable(name = "id") Long id, Model model) {
        StickyNoteDto noteDto = this.service.getNoteById(id);
        List<NoteDto> subNotes = noteService.getAllNotes(id);
        model.addAttribute("note", noteDto);
        model.addAttribute("subNotes", subNotes);
        return "sticky-note";
    }

    @GetMapping("edit-sticky-note/{id}")
    public String editStickyNote(@PathVariable(name = "id") Long id, Model model) {
        StickyNoteDto noteDto = this.service.getNoteById(id);
        model.addAttribute("note", noteDto);
        return "edit-sticky-note";
    }

    @PostMapping("add")
    public String addNewNote(@ModelAttribute("dto") AddStickyNoteDto dto) {
        service.addNote(dto);
        return "redirect:/";
    }

    @PostMapping("update/{id}")
    public String updateNote(@PathVariable(name = "id") Long id, @ModelAttribute("dto") UpdateStickyNoteDto dto) {
        service.update(dto, id);
        return "redirect:/edit-sticky-note/" + id;
    }

}
