package org.example.librarymanagement.Exception;

public class ReaderAlreadyExistsException extends RuntimeException {
    public ReaderAlreadyExistsException(String message) {
        super(message);
    }
}