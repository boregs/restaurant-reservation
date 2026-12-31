package com.bookingtable.api.exception;

public class FailedUpdateException extends RuntimeException {
    public FailedUpdateException(String message) {
        super(message);
    }
}
