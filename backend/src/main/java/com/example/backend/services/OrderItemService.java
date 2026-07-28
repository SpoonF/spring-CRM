package com.example.backend.services;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.order.OrderCreateDto;
import com.example.backend.dto.order.OrderResponseDto;
import com.example.backend.dto.orderItem.OrderItemCreateDto;
import com.example.backend.dto.orderItem.OrderItemResponseDto;
import com.example.backend.dto.orderItem.OrderItemUpdateDto;
import com.example.backend.entity.OrderItem;
import com.example.backend.mapper.OrderItemMapper;
import com.example.backend.repository.OrderItemRepository;
import com.example.backend.repository.OrderRepository;

import jakarta.validation.Valid;


@Service
public class OrderItemService {
    @Autowired private OrderItemRepository repository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private OrderItemMapper mapper;

    public List<OrderItemResponseDto> findAll() {
        List<OrderItemResponseDto> list = repository.findAll().stream().map((OrderItem orderItem) -> {
            return mapper.toResponseDto(orderItem);
        }).toList();

        return list;
    }

    public OrderItemResponseDto find(Long id) {
        OrderItem orderItem = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        return mapper.toResponseDto(orderItem);
    }

    public OrderItemResponseDto create(OrderItemCreateDto dto) {
        OrderItem orderItem = mapper.toEntity(dto);
        return mapper.toResponseDto(repository.save(orderItem));
    }

    public OrderItemResponseDto update(Long id, OrderItemUpdateDto dto) {
        OrderItem orderItem = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        mapper.updateEntityFromDto(dto, orderItem);
        return mapper.toResponseDto(orderItem);
    }

    public void delete(Long id) {
        OrderItem product = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        repository.delete(product);
    }

    public List<OrderItemResponseDto> findAllByOrderId(Long orderId) {
       return mapper.toResponseDtoList(repository.findAllByOrderId(orderId));
    }

    public @Nullable List<OrderItemResponseDto> createManyItems(Long orderId, List<OrderItemCreateDto> dto) {
        List<OrderItem> orderItems = mapper.toEntityList(dto).stream().map((OrderItem item) -> {
            item.setOrder(orderRepository.getReferenceById(orderId));
            return item;
        }).toList();

        return mapper.toResponseDtoList(repository.saveAll(orderItems));
    }
}