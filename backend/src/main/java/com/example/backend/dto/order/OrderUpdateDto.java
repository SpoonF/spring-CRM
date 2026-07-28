package com.example.backend.dto.order;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.*;

public record OrderUpdateDto(
    @Min(0) BigDecimal price,
    @NotEmpty List<Long> products
) {}




