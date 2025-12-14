package com.sonny.notex.note.service;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.model.Note;
import com.sonny.notex.repository.NoteRepository;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.impl.NoteServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias de la logica de negocio")
public class NoteServiceTest {

    @Mock
    private NoteRepository noteRepository;

    @InjectMocks
    private NoteServiceImpl noteService;

    @Test
    @DisplayName("Verificación de metodo de creación de nota cuando la solicitud es valida")
    public void whenRequestIsValidThenReturnDtoOfNote() {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        when(noteRepository.existsNoteTitle(request.getTitle())).thenReturn(false);

        var savedNote = new Note(1L, request.getTitle(), request.getContent());
        when(noteRepository.save(any(Note.class))).thenReturn(savedNote);

        NoteDTO resultNote = noteService.createNote(request);

        assertAll("Verificación de campos devueltos",
                () -> assertNotNull(resultNote.getId()),
                () -> assertEquals(request.getTitle(), resultNote.getTitle()),
                () -> assertEquals(request.getContent(), resultNote.getContent())
        );

        verify(noteRepository, times(1)).existsNoteTitle(request.getTitle());
        verify(noteRepository, times(1)).save(any(Note.class));

    }

    @Test
    @DisplayName("Verificación de lanzamiento de exception cuando el titulo ya esta registrado")
    public void whenTitleIsDuplicatedThenThrowDuplicatedTitleException() {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        when(noteRepository.existsNoteTitle(title)).thenReturn(true);

        assertThrows(DuplicateNoteTitleException.class,
                () -> noteService.createNote(request));

        verify(noteRepository, never()).save(any(Note.class));
        verify(noteRepository, times(1)).existsNoteTitle(request.getTitle());


    }




}
