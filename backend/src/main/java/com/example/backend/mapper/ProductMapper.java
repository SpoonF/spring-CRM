package com.example.backend.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.product.*;
import com.example.backend.entity.Product;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {
    ProductResponseDto toResponseDto(Product product);
    Product toEntity(ProductCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ProductUpdateDto updateDto, @MappingTarget Product product);

    List<ProductResponseDto> toResponseDtoList(List<Product> products);
    List<Product> toEntityList(List<ProductCreateDto> createDtos);
    
}