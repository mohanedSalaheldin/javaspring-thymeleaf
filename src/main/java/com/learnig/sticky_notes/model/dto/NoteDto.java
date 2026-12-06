package com.learnig.sticky_notes.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class NoteDto {
    private Long id;
    private Long stickyNoteId;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
