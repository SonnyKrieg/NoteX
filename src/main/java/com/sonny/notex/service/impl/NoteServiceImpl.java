package com.sonny.notex.service.impl;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.mapper.NoteMapper;
import com.sonny.notex.model.Note;
import com.sonny.notex.repository.NoteRepository;
import com.sonny.notex.request.CreateNoteRequest;
import com.sonny.notex.service.NoteService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    @Override
    public NoteDTO createNote(CreateNoteRequest request) {

        if (noteRepository.existsNoteTitle(request.getTitle()))
            throw new DuplicateNoteTitleException(request.getTitle());

        Note note = Note.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();

        note = noteRepository.save(note);
        return NoteMapper.toDTO(note);
    }

}
