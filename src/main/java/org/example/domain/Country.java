package org.example.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.JsonNode;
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
        @Size(min = 2 , max = 3)
        String code,
        @NotNull
        JsonNode coordinates
) {
}
