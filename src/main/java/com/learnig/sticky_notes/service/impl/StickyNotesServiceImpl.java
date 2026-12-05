package com.learnig.sticky_notes.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.learnig.sticky_notes.model.dto.AddStickyNoteDto;
import com.learnig.sticky_notes.model.dto.StickyNoteDto;
import com.learnig.sticky_notes.model.dto.UpdateStickyNoteDto;
import com.learnig.sticky_notes.model.entity.StickyNote;
import com.learnig.sticky_notes.model.enums.StickyNoteStatus;
import com.learnig.sticky_notes.model.mapper.StickyNoteMapper;
import com.learnig.sticky_notes.repository.StickyNoteRepo;
import com.learnig.sticky_notes.service.StickyNotesService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StickyNotesServiceImpl implements StickyNotesService {
    private final StickyNoteRepo repo;
    private final StickyNoteMapper mapper;

    @Override
    public AddStickyNoteDto addNote(AddStickyNoteDto dto) {
        StickyNote note = this.mapper.toEntity(dto);
        note.setStatus(StickyNoteStatus.DISABLED);
        StickyNote savedEntity = repo.save(note);
        return this.mapper.toAddDto(savedEntity);
    }

    @Override
    public List<StickyNoteDto> getAllNotes() {
        List<StickyNote> all = this.repo.findAll();
        return this.mapper.toDtos(all);
    }

    @Override
    public StickyNoteDto getNoteById(Long id) {
        Optional<StickyNote> entity = repo.findById(id);
        return this.mapper.toDto(entity.get());
    }

    @Override
    public void update(UpdateStickyNoteDto dto, Long id) {
        StickyNote note = this.mapper.toEntity(dto);
        note.setId(id);
        repo.save(note);
    }

}
