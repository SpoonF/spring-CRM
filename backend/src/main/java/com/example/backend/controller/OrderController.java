package com.example.backend.controller;

import java.util.List;
import java.util.Optional;

import com.example.backend.dto.order.*;
import com.example.backend.dto.orderItem.*;
import com.example.backend.services.OrderItemService;
import com.example.backend.services.OrderService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @Autowired private OrderService orderService;
    @Autowired private OrderItemService orderItemService;

    @GetMapping()
    public ResponseEntity<List<OrderResponseDto>> findAll() {
        List<OrderResponseDto> orders = orderService.findAll();
            
        return new ResponseEntity<List<OrderResponseDto>>(orders, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDto> find(@PathVariable Long id) {
        return new ResponseEntity<OrderResponseDto>(orderService.find(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<OrderResponseDto> create(@Valid @RequestBody OrderCreateDto dto) {
        return new ResponseEntity<OrderResponseDto>(orderService.create(dto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderResponseDto> update(@PathVariable Long id, @RequestBody OrderUpdateDto dto) {
        return new ResponseEntity<OrderResponseDto>(orderService.update(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            orderService.delete(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{orderId}/items")
    public ResponseEntity<List<OrderItemResponseDto>> findAllItems(
        @PathVariable Long orderId
    ) {
        List<OrderItemResponseDto> orderItems = orderItemService.findAllByOrderId(orderId);
            
        return new ResponseEntity<List<OrderItemResponseDto>>(orderItems, HttpStatus.OK);
    }

    // @PostMapping("/{orderId}/items")
    // public ResponseEntity<OrderResponseDto> createItem(@Valid @RequestBody OrderCreateDto dto) {
    //     return new ResponseEntity<OrderResponseDto>(orderService.create(dto), HttpStatus.OK);
    // }

    @PostMapping("/{orderId}/items")
    public ResponseEntity<List<OrderItemResponseDto>> createManyItems(
        @PathVariable Long orderId,
        @Valid @RequestBody List<OrderItemCreateDto> dto
    ) {
        return new ResponseEntity<List<OrderItemResponseDto>>(orderItemService.createManyItems(orderId, dto), HttpStatus.OK);
    }

    // @PutMapping("/{id}")
    // public ResponseEntity<OrderResponseDto> update(@PathVariable Long id, @RequestBody OrderUpdateDto dto) {
    //     return new ResponseEntity<OrderResponseDto>(orderService.update(id, dto), HttpStatus.OK);
    // }

}
