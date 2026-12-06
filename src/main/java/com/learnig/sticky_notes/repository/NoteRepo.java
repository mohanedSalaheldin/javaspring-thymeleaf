package com.learnig.sticky_notes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learnig.sticky_notes.model.entity.Note;

public interface NoteRepo extends JpaRepository<Note, Long> {
    List<Note> findByStickyNoteIdOrderByIdDesc(Long id);
}
