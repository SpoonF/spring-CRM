package com.example.backend.dto.order;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record OrderCreateDto(
    @Min(0) BigDecimal price,
    @NotNull Long client_id
    // @NotEmpty List<Long> products
) {
}


