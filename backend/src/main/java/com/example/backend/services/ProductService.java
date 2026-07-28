package com.example.backend.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.dto.product.ProductCreateDto;
import com.example.backend.dto.product.ProductResponseDto;
import com.example.backend.entity.Product;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired private ProductRepository repository;
    @Autowired private ProductMapper mapper;

    public List<ProductResponseDto> findAll() {
        List<ProductResponseDto> list = repository.findAll().stream().map((Product product) -> {
            return mapper.toResponseDto(product);
        }).toList();

        return list;
    }

    public Optional<ProductResponseDto> find(Long id) {
        Optional<Product> product = repository.findById(id);

        if(product.isEmpty()) { 
            throw new Error("Product with id " + id + " not found", null);
        }

        return Optional.of(mapper.toResponseDto(product.get()));
    }

    public ProductResponseDto create(ProductCreateDto dto) {
        Product product = mapper.toEntity(dto);
        return mapper.toResponseDto(repository.save(product));
    }

    public ProductResponseDto update(Long id, ClientUpdateDto dto) {
        Optional<Product> product = repository.findById(id);

        if(product.isEmpty()) { 
            throw new Error("Product with id " + id + " not found", null);
        }

        mapper.updateEntityFromDto(dto, product.get());
        return mapper.toResponseDto(product.get());
    }

    public void delete(Long id) {
        Optional<Product> product = repository.findById(id);

        if(product.isEmpty()) { 
            throw new Error("Product with id " + id + " not found", null);
        }

        repository.delete(product.get());
    }

}
