package com.portshop.order_service.cart.presentation.exception;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * Represents a standardized error response returned by the REST API.
 *
 * <p>Contains information about when the error occurred, the HTTP status,
 * the error description, a human-readable message, and the request path.</p>
 *
 * @param timestamp the date and time when the error occurred,
 *                  formatted as {@code yyyy-MM-dd HH:mm:ss}
 * @param status    the HTTP status code
 * @param error     the HTTP status description
 * @param message   a human-readable description of the error
 * @param path      the URI of the request that caused the error
 */
public record ErrorResponse(
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {}
