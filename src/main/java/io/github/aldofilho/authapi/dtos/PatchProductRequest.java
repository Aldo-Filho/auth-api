package io.github.aldofilho.authapi.dtos;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PatchProductRequest(
        @Size(max = 100)
        @Pattern(regexp = "(?s).*\\S.*", message = "The name cannot be blank")
        String name,

        @Size(max = 200)
        String description,

        @PositiveOrZero
        @Digits(integer = 10, fraction = 2)
        BigDecimal cost,

        @Positive
        @Digits(integer = 10, fraction = 2)
        BigDecimal price
) {
}
