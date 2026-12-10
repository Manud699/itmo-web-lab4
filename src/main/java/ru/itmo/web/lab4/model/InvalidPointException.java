package ru.itmo.web.lab4.model;

/**
 * Thrown when x, y or r sent by the client are missing or out of range.
 */
public class InvalidPointException extends RuntimeException {

    public InvalidPointException(String message) {
        super(message);
    }
}
