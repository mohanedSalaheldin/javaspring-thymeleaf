
package com.learnig.sticky_notes.model.dto;

import com.learnig.sticky_notes.model.enums.StickyNoteStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UpdateStickyNoteDto {
    private String description;
    private String name;
    private String color;
    private StickyNoteStatus status;

}
