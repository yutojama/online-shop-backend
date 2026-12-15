package com.portshop.order_service.cart.infrastructure.security.exception;

public class UnauthenticatedUserException extends RuntimeException {
    public UnauthenticatedUserException() {
        super("User is not authenticated.");
    }
}
