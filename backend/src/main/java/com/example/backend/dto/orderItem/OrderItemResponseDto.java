package com.example.backend.dto.orderItem;

import java.math.BigDecimal;

import com.example.backend.dto.product.ProductResponseDto;

public record OrderItemResponseDto(
    Long id,
    Integer quantity,
    BigDecimal price,
    Long order_id,
    ProductResponseDto product
) { }
