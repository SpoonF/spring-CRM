package com.example.backend.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.dto.product.ProductCreateDto;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    ProductResponseDto toResponseDto(Product product);
    Product toEntity(ProductCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ClientUpdateDto updateDto, @MappingTarget Product product);
    
}