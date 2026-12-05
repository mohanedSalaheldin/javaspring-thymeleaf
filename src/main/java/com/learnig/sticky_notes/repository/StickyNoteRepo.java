package com.learnig.sticky_notes.repository;

import org.springframework.data.jpa.repository.*;
import com.learnig.sticky_notes.model.entity.StickyNote;

public interface StickyNoteRepo extends  JpaRepository<StickyNote,Long>{
    
}
