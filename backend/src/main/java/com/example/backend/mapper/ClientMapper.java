package com.example.backend.mapper;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.backend.dto.client.*;
import com.example.backend.entity.Client;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClientMapper {
    ClientResponseDto toResponseDto(Client client);
    Client toEntity(ClientCreateDto createDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(ClientUpdateDto updateDto, @MappingTarget Client client);

    List<ClientResponseDto> toResponseDtoList(List<Client> products);
    List<Client> toEntityList(List<ClientCreateDto> createDtos);
    
}