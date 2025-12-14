package com.sonny.notex.controller.handler;

import com.sonny.notex.controller.NoteController;
import com.sonny.notex.exception.DuplicateNoteTitleException;
import com.sonny.notex.utils.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;

@ControllerAdvice(assignableTypes = NoteController.class)
public class NoteExceptionHandler {

    @ExceptionHandler(DuplicateNoteTitleException.class)
    public ResponseEntity<ErrorResponse> handleDuplicatedNoteTitleException(
            DuplicateNoteTitleException ex,
            HttpServletRequest request
    ) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .error("Solicitud invalida")
                .status(HttpStatus.CONFLICT.value())
                .messages(List.of(ex.getMessage()))
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }






}
