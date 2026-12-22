package ru.aston.hometask;

import java.io.IOException;

public class ParserException extends IOException {

    public ParserException() {
    }

    public ParserException(String message) {
        super(message);
    }

    public ParserException(String message, Throwable cause) {
        super(message, cause);
    }
}
