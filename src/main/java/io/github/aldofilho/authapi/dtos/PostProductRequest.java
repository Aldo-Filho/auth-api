package io.github.aldofilho.authapi.dtos;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PostProductRequest(
        @NotBlank
        @Size(max = 100)
        String name,

        @Size(max = 200)
        String description,

        @NotNull
        @PositiveOrZero
        @Digits(integer = 10, fraction = 2)
        BigDecimal cost,

        @NotNull
        @Positive
        @Digits(integer = 10, fraction = 2)
        BigDecimal price
) {
}
