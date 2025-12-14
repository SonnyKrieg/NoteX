package com.sonny.notex.note.repository;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.repository.NoteRepository;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.NoteService;
import com.sonny.notex.service.impl.NoteServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(NoteServiceImpl.class)
@DisplayName("Pruebas de integración de la capa de persistencia")
public class NoteRepositoryTest {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private NoteService noteService;

    @Test
    public void whenRequestIsValidThenReturnDTO() {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        NoteDTO resultDTO = noteService.createNote(request);

        assertNotNull(resultDTO.getId());
        assertEquals(request.getTitle(), resultDTO.getTitle());
        assertEquals(request.getContent(), resultDTO.getContent());

    }

    @Test
    public void whenTitleIsDuplicatedThenThrowException() {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        NoteDTO resultDTO = noteService.createNote(request);

        assertThrows(DuplicateNoteTitleException.class,
                () -> noteService.createNote(request));


    }


}
