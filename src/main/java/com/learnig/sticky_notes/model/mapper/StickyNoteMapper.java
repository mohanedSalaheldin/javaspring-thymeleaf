package com.learnig.sticky_notes.model.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.learnig.sticky_notes.model.dto.AddStickyNoteDto;
import com.learnig.sticky_notes.model.dto.StickyNoteDto;
import com.learnig.sticky_notes.model.dto.UpdateStickyNoteDto;
import com.learnig.sticky_notes.model.entity.StickyNote;

@Mapper(componentModel = "spring")
public interface StickyNoteMapper {
    StickyNoteDto toDto(StickyNote entity);

    AddStickyNoteDto toAddDto(StickyNote entity);

    StickyNote toEntity(StickyNoteDto dto);

    StickyNote toEntity(UpdateStickyNoteDto dto);

    StickyNote toEntity(AddStickyNoteDto dto);

    List<StickyNote> toEntities(List<StickyNoteDto> dtos);

    List<StickyNoteDto> toDtos(List<StickyNote> entities);
}
