package com.learnig.sticky_notes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learnig.sticky_notes.model.dto.AddNoteDto;
import com.learnig.sticky_notes.model.dto.NoteDto;

@Service
public interface NoteService {
    AddNoteDto addNote(AddNoteDto dto, Long id);

    List<NoteDto> getAllNotes(Long id);

    NoteDto getNoteById(Long id);

    void delete(Long id);

    // void update(UpdateNoteDto dto, Long id);
}
