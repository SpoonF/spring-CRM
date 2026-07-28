package com.example.backend.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.client.ClientCreateDto;
import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.entity.Client;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClientMapper {
    ClientResponseDto toResponseDto(Client client);
    Client toEntity(ClientCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ClientUpdateDto updateDto, @MappingTarget Client client);
    
}