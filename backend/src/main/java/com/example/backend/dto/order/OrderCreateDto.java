package com.example.backend.dto.order;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.*;

public record OrderCreateDto(
    @Min(0) BigDecimal price,
    @NotNull Long client_id
    // @NotEmpty List<Long> products
) {
}


