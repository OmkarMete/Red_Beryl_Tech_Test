package com.jsp.quantity.exception;

public class PreorderNotFoundException extends RuntimeException {

    public PreorderNotFoundException(String message) {
        super(message);
    }
}