
package com.learnig.sticky_notes.model.dto;

import java.time.LocalDateTime;

import com.learnig.sticky_notes.model.enums.StickyNoteStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class StickyNoteDto {
    private Long id;
    private String description;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private StickyNoteStatus status;
    private String color;
}
