package com.example.backend.controller;

import java.util.List;
import java.util.Optional;

import com.example.backend.dto.client.ClientCreateDto;
import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.services.ClientService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {
    @Autowired private ClientService clientService;

    @GetMapping()
    public ResponseEntity<List<ClientResponseDto>> findAll() {
        List<ClientResponseDto> clients = clientService.findAll();
            
        return new ResponseEntity<List<ClientResponseDto>>(clients, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> find(@PathVariable Long id) {
        return new ResponseEntity<ClientResponseDto>(clientService.find(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<ClientResponseDto> create(@Valid @RequestBody ClientCreateDto dto) {
        return new ResponseEntity<ClientResponseDto>(clientService.create(dto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDto> update(@PathVariable Long id, @RequestBody ClientUpdateDto dto) {
        return new ResponseEntity<ClientResponseDto>(clientService.update(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            clientService.delete(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
