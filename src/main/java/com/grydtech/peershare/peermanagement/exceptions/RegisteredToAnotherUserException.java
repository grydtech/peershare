package com.grydtech.peershare.peermanagement.exceptions;

public class RegisteredToAnotherUserException extends Exception {

    public RegisteredToAnotherUserException(String message) {
        super(message);
    }
}
