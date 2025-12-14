package com.sonny.notex.repository;

import com.sonny.notex.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface NoteRepository extends JpaRepository<Note, Long> {

    @Query("""
            SELECT CASE WHEN COUNT(n) > 0 THEN true ELSE false END
            FROM Note n
            WHERE n.title = :title
            """)
    public boolean existsNoteTitle(@Param("title") String title);




}
