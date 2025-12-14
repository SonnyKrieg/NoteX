package com.sonny.notex.service.impl;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.mapper.NoteMapper;
import com.sonny.notex.model.Note;
import com.sonny.notex.repository.NoteRepository;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.NoteService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    @Override
    public NoteDTO createNote(CreateNoteRequest request) {

        if (noteRepository.existsNoteTitle(request.getTitle())) {
            log.error("El titulo {} ya esta registrado.", request.getTitle());
            throw new DuplicateNoteTitleException(request.getTitle());
        }


        Note note = Note.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        note = noteRepository.save(note);
        log.info("La nota con titulo {} se guardo en la bd.", request.getTitle());

        return NoteMapper.toDTO(note);
    }

}
