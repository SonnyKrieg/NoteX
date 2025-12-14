package com.sonny.notex.controller;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.NoteService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = NoteController.URL)
@AllArgsConstructor
@Slf4j
public class NoteController {

    public static final String URL = "/api/note";

    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<NoteDTO> createNote(@Valid @RequestBody CreateNoteRequest request) {

        log.info("Creando nota con titulo {}.", request.getTitle());
        NoteDTO noteDTO = noteService.createNote(request);

        log.info("La nota con titulo {} se creó correctamente.", request.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED).body(noteDTO);
    }

}
