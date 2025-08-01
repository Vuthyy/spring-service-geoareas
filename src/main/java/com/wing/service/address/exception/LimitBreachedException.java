package com.wing.service.address.exception;

public class LimitBreachedException extends RuntimeException {
    public LimitBreachedException(String message) {
        super(message);
    }
}