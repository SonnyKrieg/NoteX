package com.sonny.notex.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateNoteRequest {

    @NotBlank(message = "Debe proporcionar un titulo para la nota")
    @Size(min = 5, max = 75, message = "EL titulo debe tener entre 5 y 75 caracteres")
    private String title;

    @NotBlank(message = "Debe proporcionar un contenido para la nota")
    private String content;

}
