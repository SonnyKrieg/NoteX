package com.sonny.notex.exception;

public class DuplicateNoteTitleException extends RuntimeException {

    private final String title;

    public DuplicateNoteTitleException(String title) {
        super(String.format("El titulo %s ya se encuentra registrado.", title));
        this.title = title;
    }
}
