package com.pathseven.todoapi.exception;

public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(Long id) {
        super("ID=" + id + " olan todo bulunamadı!");
    }
}
