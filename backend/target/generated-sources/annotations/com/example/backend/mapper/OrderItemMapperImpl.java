package com.example.backend.mapper;

import com.example.backend.dto.orderItem.OrderItemCreateDto;
import com.example.backend.dto.orderItem.OrderItemResponseDto;
import com.example.backend.dto.orderItem.OrderItemUpdateDto;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.entity.OrderItem;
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
public class OrderItemMapperImpl implements OrderItemMapper {

    @Override
    public OrderItemResponseDto toResponseDto(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        Long id = null;
        Integer quantity = null;
        BigDecimal price = null;
        ProductResponseDto product = null;

        id = orderItem.getId();
        quantity = orderItem.getQuantity();
        price = orderItem.getPrice();
        product = toProductResponseDto( orderItem.getProduct() );

        Long order_id = orderItem.getOrder().getId();

        OrderItemResponseDto orderItemResponseDto = new OrderItemResponseDto( id, quantity, price, order_id, product );

        return orderItemResponseDto;
    }

    @Override
    public OrderItem toEntity(OrderItemCreateDto createDto) {
        if ( createDto == null ) {
            return null;
        }

        OrderItem orderItem = new OrderItem();

        orderItem.setQuantity( createDto.quantity() );
        orderItem.setPrice( createDto.price() );

        return orderItem;
    }

    @Override
    public void updateEntityFromDto(OrderItemUpdateDto updateDto, OrderItem orderItem) {
        if ( updateDto == null ) {
            return;
        }

        if ( updateDto.quantity() != null ) {
            orderItem.setQuantity( updateDto.quantity() );
        }
        if ( updateDto.price() != null ) {
            orderItem.setPrice( updateDto.price() );
        }
    }

    @Override
    public List<OrderItemResponseDto> toResponseDtoList(List<OrderItem> orderItems) {
        if ( orderItems == null ) {
            return null;
        }

        List<OrderItemResponseDto> list = new ArrayList<OrderItemResponseDto>( orderItems.size() );
        for ( OrderItem orderItem : orderItems ) {
            list.add( toResponseDto( orderItem ) );
        }

        return list;
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemCreateDto> createDtos) {
        if ( createDtos == null ) {
            return null;
        }

        List<OrderItem> list = new ArrayList<OrderItem>( createDtos.size() );
        for ( OrderItemCreateDto orderItemCreateDto : createDtos ) {
            list.add( toEntity( orderItemCreateDto ) );
        }

        return list;
    }

    @Override
    public ProductResponseDto toProductResponseDto(Product product) {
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
}
