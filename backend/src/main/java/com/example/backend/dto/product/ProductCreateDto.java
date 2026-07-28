package com.example.backend.dto.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record ProductCreateDto(
    @NotBlank @Size(min = 2) String name,
    @Min(0) BigDecimal price
) {}


