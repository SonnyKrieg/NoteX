package com.sonny.notex.note.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sonny.notex.controller.NoteController;
import com.sonny.notex.controller.handler.NoteExceptionHandler;
import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.NoteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NoteController.class)
@Import(NoteExceptionHandler.class)
public class NoteControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NoteService noteService;

    @Test
    public void whenRequestIsValidThenReturnDTO() throws Exception {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        var savedNote = new NoteDTO(1L, request.getTitle(), request.getContent());
        when(noteService.createNote(request)).thenReturn(savedNote);

        mockMvc.perform(post("/api/note")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value(request.getTitle()))
                .andExpect(jsonPath("$.content").value(request.getContent()));

    }

    @Test
    public void whenTitleIsDuplicatedThenThrowException() throws Exception {

        String title = "Mis objetivos";
        String content = "Quiero hacer mas ejecicio...";
        var request = new CreateNoteRequest(title, content);

        when(noteService.createNote(request))
                .thenThrow(new DuplicateNoteTitleException(request.getTitle()));

        mockMvc.perform(post("/api/note")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }




}
