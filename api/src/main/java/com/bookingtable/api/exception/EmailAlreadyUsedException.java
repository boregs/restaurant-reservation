package com.bookingtable.api.exception;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(Throwable cause) {
        super("This email is already in use", cause);
    }
}
