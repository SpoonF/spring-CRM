package com.example.backend.mapper;

import com.example.backend.dto.product.ProductCreateDto;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.dto.product.ProductUpdateDto;
import com.example.backend.entity.Product;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-30T18:01:30+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.19 (Eclipse Adoptium)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponseDto toResponseDto(Product product) {
        if ( product == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        BigDecimal price = null;

        id = product.getId();
        name = product.getName();
        price = product.getPrice();

        ProductResponseDto productResponseDto = new ProductResponseDto( id, name, price );

        return productResponseDto;
    }

    @Override
    public Product toEntity(ProductCreateDto createDto) {
        if ( createDto == null ) {
            return null;
        }

        Product product = new Product();

        product.setName( createDto.name() );
        product.setPrice( createDto.price() );

        return product;
    }

    @Override
    public void updateEntityFromDto(ProductUpdateDto updateDto, Product product) {
        if ( updateDto == null ) {
            return;
        }

        if ( updateDto.name() != null ) {
            product.setName( updateDto.name() );
        }
        if ( updateDto.price() != null ) {
            product.setPrice( updateDto.price() );
        }
    }

    @Override
    public List<ProductResponseDto> toResponseDtoList(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductResponseDto> list = new ArrayList<ProductResponseDto>( products.size() );
        for ( Product product : products ) {
            list.add( toResponseDto( product ) );
        }

        return list;
    }

    @Override
    public List<Product> toEntityList(List<ProductCreateDto> createDtos) {
        if ( createDtos == null ) {
            return null;
        }

        List<Product> list = new ArrayList<Product>( createDtos.size() );
        for ( ProductCreateDto productCreateDto : createDtos ) {
            list.add( toEntity( productCreateDto ) );
        }

        return list;
    }
}
