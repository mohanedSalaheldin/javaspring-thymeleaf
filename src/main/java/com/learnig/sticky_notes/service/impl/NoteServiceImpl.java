package com.learnig.sticky_notes.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learnig.sticky_notes.model.dto.AddNoteDto;
import com.learnig.sticky_notes.model.dto.NoteDto;
import com.learnig.sticky_notes.model.entity.Note;
import com.learnig.sticky_notes.model.mapper.NoteMapper;
import com.learnig.sticky_notes.repository.NoteRepo;
import com.learnig.sticky_notes.service.NoteService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepo repo;
    private final NoteMapper mapper;

    @Override
    public AddNoteDto addNote(AddNoteDto dto, Long id) {
        Note saved = mapper.toEntity(dto);
        saved.setStickyNoteId(id);
        return mapper.toAddDto(repo.save(saved));
    }

    @Override
    public List<NoteDto> getAllNotes(Long id) {
        List<Note> notes = repo.findByStickyNoteIdOrderByIdDesc(id);
        return mapper.toDtos(notes);
    }

    @Override
    public NoteDto getNoteById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNoteById'");
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

}
