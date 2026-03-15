package com.demo.pricing.exception;

public class InvalidQuoteRequestException extends RuntimeException {

    public InvalidQuoteRequestException(String message) {
        super(message);
    }
}
