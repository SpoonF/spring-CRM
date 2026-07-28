package com.example.backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.order.OrderCreateDto;
import com.example.backend.dto.order.OrderResponseDto;
import com.example.backend.dto.order.OrderUpdateDto;
import com.example.backend.entity.Order;
import com.example.backend.mapper.OrderMapper;
import com.example.backend.repository.OrderRepository;


@Service
public class OrderService {
    @Autowired private OrderRepository repository;
    @Autowired private OrderMapper mapper;

    public List<OrderResponseDto> findAll() {
        List<OrderResponseDto> list = repository.findAll().stream().map((Order order) -> {
            return mapper.toResponseDto(order);
        }).toList();

        return list;
    }

    public OrderResponseDto find(Long id) {
        Order order = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

        return mapper.toResponseDto(order);
    }

    public OrderResponseDto create(OrderCreateDto dto) {
        Order order = mapper.toEntity(dto);
        return mapper.toResponseDto(repository.save(order));
    }

    public OrderResponseDto update(Long id, OrderUpdateDto dto) {
        Order order = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

        mapper.updateEntityFromDto(dto, order);
        return mapper.toResponseDto(order);
    }

    public void delete(Long id) {
        Order product = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found"));

        repository.delete(product);
    }
}