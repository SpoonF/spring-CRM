package com.example.backend.dto.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.orderItem.OrderItemResponseDto;

public record OrderResponseDto(
    Long id,
    BigDecimal price,
    ClientResponseDto client,
    List<OrderItemResponseDto> items,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) { }
