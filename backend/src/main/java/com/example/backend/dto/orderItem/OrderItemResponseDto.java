package com.example.backend.dto.orderItem;

import java.math.BigDecimal;

import com.example.backend.entity.Order;
import com.example.backend.entity.Product;

public record OrderItemResponseDto(
    Long id,
    Integer quantity,
    BigDecimal price,
    Order order,
    Product product
) { }
