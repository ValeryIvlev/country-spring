package org.example.domain;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.UUID;

public record Country(
        @Null
        UUID id,
        @NotBlank
        String name,
        @NotNull
        @Size(min = 2 , max = 2)
        String code,
        @NotNull
        @Valid
        List<List<List<@Valid Point>>> coordinates
) {
    public record Point(
            @DecimalMin("-180.0")
            @DecimalMax("180.0")
            double lon,

            @DecimalMin("-90.0")
            @DecimalMax("90.0")
            double lat
    ) {
    }
}
