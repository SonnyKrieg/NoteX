package com.sonny.notex.mapper;

import com.sonny.notex.dto.NoteDTO;
import com.sonny.notex.model.Note;
import org.springframework.beans.BeanUtils;

public class NoteMapper {

    public static NoteDTO toDTO(Note note) {

        NoteDTO noteDTO = new NoteDTO();
        BeanUtils.copyProperties(note, noteDTO);

        return noteDTO;

    }

    public static Note toEntity(NoteDTO noteDTO) {

        Note note = new Note();
        BeanUtils.copyProperties(noteDTO, note);

        return note;

    }

}
