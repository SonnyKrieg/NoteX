package com.sonny.notex.service;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.request.CreateNoteRequest;

public interface NoteService {

    NoteDTO createNote(CreateNoteRequest request);

}
