package com.learnig.sticky_notes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learnig.sticky_notes.model.dto.AddStickyNoteDto;
import com.learnig.sticky_notes.model.dto.StickyNoteDto;
import com.learnig.sticky_notes.model.dto.UpdateStickyNoteDto;

@Service
public interface StickyNotesService {
    AddStickyNoteDto addNote(AddStickyNoteDto dto);

    List<StickyNoteDto> getAllNotes();

    StickyNoteDto getNoteById(Long id);

    void update(UpdateStickyNoteDto dto, Long id);
}
