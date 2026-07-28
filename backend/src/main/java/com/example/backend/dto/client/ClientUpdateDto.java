package com.example.backend.dto.client;

import jakarta.validation.constraints.*;

public record ClientUpdateDto(
    @NotBlank @Size(min = 2) String name,
    @NotBlank @Size(min = 8, max = 12) String phone
) {}




