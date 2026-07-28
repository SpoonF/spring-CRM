package com.example.backend.dto.orderItem;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record OrderItemCreateDto(
    @Min(1) Integer quantity,
    @Min(0) BigDecimal price,
    @NotNull Long product_id
) {}


