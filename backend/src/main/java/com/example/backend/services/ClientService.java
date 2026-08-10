package com.example.backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.client.ClientCreateDto;
import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.entity.Client;
import com.example.backend.mapper.ClientMapper;
import com.example.backend.repository.ClientRepository;


@Service
public class ClientService {
    @Autowired private ClientRepository repository;
    @Autowired private ClientMapper mapper;

    public List<ClientResponseDto> findAll() {
        List<ClientResponseDto> list = repository.findAll().stream().map((Client client) -> {
            return mapper.toResponseDto(client);
        }).toList();

        return list;
    }

    public ClientResponseDto find(Long id) {
        Client client = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Client not found"));

        return mapper.toResponseDto(client);
    }

    public ClientResponseDto create(ClientCreateDto dto) {
        Client client = mapper.toEntity(dto);
        return mapper.toResponseDto(repository.save(client));
    }

    public ClientResponseDto update(Long id, ClientUpdateDto dto) {
        Client client = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Client not found"));

        mapper.updateEntityFromDto(dto, client);
        repository.save(client);

        return mapper.toResponseDto(client);
    }

    public void delete(Long id) {
        Client product = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Client not found"));

        repository.delete(product);
    }
}
