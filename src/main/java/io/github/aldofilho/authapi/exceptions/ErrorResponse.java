package io.github.aldofilho.authapi.exceptions;

public record ErrorResponse(
        int status,
        String error,
        String message
) {
}
