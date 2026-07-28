package com.example.backend.mapper;

import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.order.OrderCreateDto;
import com.example.backend.dto.order.OrderResponseDto;
import com.example.backend.dto.order.OrderUpdateDto;
import com.example.backend.dto.orderItem.OrderItemResponseDto;
import com.example.backend.entity.Client;
import com.example.backend.entity.Order;
import com.example.backend.entity.OrderItem;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-28T14:22:08+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.19 (Eclipse Adoptium)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderResponseDto toResponseDto(Order order) {
        if ( order == null ) {
            return null;
        }

        Long id = null;
        BigDecimal price = null;
        ClientResponseDto client = null;
        List<OrderItemResponseDto> items = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = order.getId();
        price = order.getPrice();
        client = clientToClientResponseDto( order.getClient() );
        items = orderItemListToOrderItemResponseDtoList( order.getItems() );
        createdAt = order.getCreatedAt();
        updatedAt = order.getUpdatedAt();

        OrderResponseDto orderResponseDto = new OrderResponseDto( id, price, client, items, createdAt, updatedAt );

        return orderResponseDto;
    }

    @Override
    public Order toEntity(OrderCreateDto createDto) {
        if ( createDto == null ) {
            return null;
        }

        Order order = new Order();

        order.setPrice( createDto.price() );

        return order;
    }

    @Override
    public void updateEntityFromDto(OrderUpdateDto updateDto, Order order) {
        if ( updateDto == null ) {
            return;
        }

        if ( updateDto.price() != null ) {
            order.setPrice( updateDto.price() );
        }
    }

    protected ClientResponseDto clientToClientResponseDto(Client client) {
        if ( client == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String phone = null;

        id = client.getId();
        name = client.getName();
        phone = client.getPhone();

        ClientResponseDto clientResponseDto = new ClientResponseDto( id, name, phone );

        return clientResponseDto;
    }

    protected OrderItemResponseDto orderItemToOrderItemResponseDto(OrderItem orderItem) {
        if ( orderItem == null ) {
            return null;
        }

        Long id = null;
        Integer quantity = null;
        BigDecimal price = null;

        id = orderItem.getId();
        quantity = orderItem.getQuantity();
        price = orderItem.getPrice();

        Long order_id = null;
        Long product_id = null;

        OrderItemResponseDto orderItemResponseDto = new OrderItemResponseDto( id, quantity, price, order_id, product_id );

        return orderItemResponseDto;
    }

    protected List<OrderItemResponseDto> orderItemListToOrderItemResponseDtoList(List<OrderItem> list) {
        if ( list == null ) {
            return null;
        }

        List<OrderItemResponseDto> list1 = new ArrayList<OrderItemResponseDto>( list.size() );
        for ( OrderItem orderItem : list ) {
            list1.add( orderItemToOrderItemResponseDto( orderItem ) );
        }

        return list1;
    }
}
