package com.example.backend.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.order.*;
// import com.example.backend.dto.orderItem.OrderItemResponseDto;
import com.example.backend.entity.Order;
// import com.example.backend.entity.OrderItem;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {
    OrderResponseDto toResponseDto(Order order);
    Order toEntity(OrderCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(OrderUpdateDto updateDto, @MappingTarget Order order);
 
    List<OrderResponseDto> toResponseDtoList(List<Order> orders);
    List<Order> toEntityList(List<OrderCreateDto> createDtos);

    // List<OrderItemResponseDto> toOrderItemResponseDtoList(List<OrderItem> orderItems);
}