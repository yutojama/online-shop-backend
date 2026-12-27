package com.portshop.order_service.cart.presentation.exception;

import com.portshop.order_service.cart.domain.exception.*;
import com.portshop.order_service.exception.OrderNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/**
 * Global exception handler that converts application and domain exceptions
 * into appropriate HTTP error responses.
 *
 * <p>Provides centralized exception handling for REST controllers,
 * ensuring that clients receive consistent error response structures
 * without exposing internal implementation details.</p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles exceptions thrown when a cart already exists for a user.
     *
     * @param e       the exception containing information about the existing cart
     * @param request the HTTP request that triggered the exception
     * @return a {@link ResponseEntity} containing a 409 Conflict response
     */
    @ExceptionHandler(CartAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleCartAlreadyExists(
            CartAlreadyExistsException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                request.getRequestURI()
        );
    }

    /**
     * Handles exceptions caused by cart items that do not belong to the
     * specified cart.
     *
     * @param e       the exception containing information about the ownership violation
     * @param request the HTTP request that triggered the exception
     * @return a {@link ResponseEntity} containing a 409 Conflict response
     */
    @ExceptionHandler(CartItemOwnershipException.class)
    public ResponseEntity<ErrorResponse> handleCartItemOwnership(
            CartItemOwnershipException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.CONFLICT,
                e.getMessage(),
                request.getRequestURI()
        );
    }

    /**
     * Handles exceptions thrown when a requested cart cannot be found.
     *
     * @param e       the exception containing information about the missing cart
     * @param request the HTTP request that triggered the exception
     * @return a {@link ResponseEntity} containing a 404 Not Found response
     */
    @ExceptionHandler(CartNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCartNotFound(
            CartNotFoundException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.NOT_FOUND,
                e.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientStock(
            InsufficientStockException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(InvalidCartItemQuantityException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCartItemQuantity(
            InvalidCartItemQuantityException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                e.getMessage(),
                request.getRequestURI()
        );
    }


    /**
     * Handles {@link IllegalArgumentException} and returns a
     * {@code 400 Bad Request} response.
     *
     * @param e       the exception that was thrown
     * @param request the HTTP request that caused the exception
     * @return a response containing error details and the request URI
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Illegal argument, check if input is null",
                request.getRequestURI()
        );
    }

    /**
     * Handles unexpected exceptions that are not covered by other handlers.
     *
     * <p>Returns a generic error message to avoid exposing internal
     * implementation details to API clients.</p>
     *
     * @param e       the unexpected exception
     * @param request the HTTP request that triggered the exception
     * @return a {@link ResponseEntity} containing a 500 Internal Server Error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedException(
            Exception e,
            HttpServletRequest request
    ) {
        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexcepted error occurred",
                request.getRequestURI()
        );
    }


    /**
     * Builds a standardized error response using the provided HTTP status,
     * message, and request path.
     *
     * @param status  the HTTP status to return
     * @param message the error message to include in the response
     * @param path    the URI of the request that caused the exception
     * @return a {@link ResponseEntity} containing the error response
     */
    private ResponseEntity<ErrorResponse> buildResponse(
            HttpStatus status,
            String message,
            String path
    ) {
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                path
        );
        return ResponseEntity.status(status).body(response);
    }

}
