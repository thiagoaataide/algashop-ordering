package com.algaworks.algashop.ordering.presentation;

public class UnprocessableEntityException extends RuntimeException{

    public UnprocessableEntityException() {
        super();
    }

    public UnprocessableEntityException(String message) {
        super(message);
    }

    public UnprocessableEntityException(String message, Throwable cause) {
        super(message, cause);
    }
}
