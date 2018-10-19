package com.grydtech.peershare.exceptions;

public class RegisteredToAnotherUserException extends Exception {

    public RegisteredToAnotherUserException(String message) {
        super(message);
    }
}
