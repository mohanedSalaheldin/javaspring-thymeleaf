package com.learnig.sticky_notes.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.learnig.sticky_notes.model.dto.AddNoteDto;
import com.learnig.sticky_notes.model.dto.NoteDto;
import com.learnig.sticky_notes.model.entity.Note;

@Mapper(componentModel = "spring")
public interface NoteMapper {
    NoteDto toDto(Note entity);

    AddNoteDto toAddDto(Note entity);

    Note toEntity(NoteDto dto);

    // Note toEntity(UpdateNoteDto dto);

    Note toEntity(AddNoteDto dto);

    List<Note> toEntities(List<NoteDto> dtos);

    List<NoteDto> toDtos(List<Note> entities);
}
