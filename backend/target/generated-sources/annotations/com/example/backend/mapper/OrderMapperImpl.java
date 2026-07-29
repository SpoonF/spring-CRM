package com.example.backend.mapper;

import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.order.OrderCreateDto;
import com.example.backend.dto.order.OrderResponseDto;
import com.example.backend.dto.order.OrderUpdateDto;
import com.example.backend.dto.orderItem.OrderItemResponseDto;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.entity.Client;
import com.example.backend.entity.Order;
import com.example.backend.entity.OrderItem;
import com.example.backend.entity.Product;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-29T12:02:47+0000",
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

    @Override
    public List<OrderResponseDto> toResponseDtoList(List<Order> orders) {
        if ( orders == null ) {
            return null;
        }

        List<OrderResponseDto> list = new ArrayList<OrderResponseDto>( orders.size() );
        for ( Order order : orders ) {
            list.add( toResponseDto( order ) );
        }

        return list;
    }

    @Override
    public List<Order> toEntityList(List<OrderCreateDto> createDtos) {
        if ( createDtos == null ) {
            return null;
        }

        List<Order> list = new ArrayList<Order>( createDtos.size() );
        for ( OrderCreateDto orderCreateDto : createDtos ) {
            list.add( toEntity( orderCreateDto ) );
        }

        return list;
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

    protected ProductResponseDto productToProductResponseDto(Product product) {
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

    protected OrderItemResponseDto orderItemToOrderItemResponseDto(OrderItem orderItem) {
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
        product = productToProductResponseDto( orderItem.getProduct() );

        Long order_id = null;

        OrderItemResponseDto orderItemResponseDto = new OrderItemResponseDto( id, quantity, price, order_id, product );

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
