package com.example.backend.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.orderItem.*;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.entity.OrderItem;
import com.example.backend.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderItemMapper {
    @Mapping(target = "order_id", expression = "java(orderItem.getOrder().getId())")
    OrderItemResponseDto toResponseDto(OrderItem orderItem);
    OrderItem toEntity(OrderItemCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(OrderItemUpdateDto updateDto, @MappingTarget OrderItem orderItem);

    List<OrderItemResponseDto> toResponseDtoList(List<OrderItem> orderItems);
    List<OrderItem> toEntityList(List<OrderItemCreateDto> createDtos);

    ProductResponseDto toProductResponseDto(Product product);
}