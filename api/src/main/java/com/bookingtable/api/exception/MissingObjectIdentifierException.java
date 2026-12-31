package com.bookingtable.api.exception;

public class MissingObjectIdentifierException extends RuntimeException {
    public MissingObjectIdentifierException(String message) {
        super(message);
    }
}
