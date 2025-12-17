package org.example.domain;

import jakarta.validation.constraints.NotBlank;

public record UpdateCountryNameRequest(
        @NotBlank
        String name
) {
}