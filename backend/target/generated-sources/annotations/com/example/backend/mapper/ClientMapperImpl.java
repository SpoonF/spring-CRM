package com.example.backend.mapper;

import com.example.backend.dto.client.ClientCreateDto;
import com.example.backend.dto.client.ClientResponseDto;
import com.example.backend.dto.client.ClientUpdateDto;
import com.example.backend.entity.Client;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-10T17:00:46+0000",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.19 (Eclipse Adoptium)"
)
@Component
public class ClientMapperImpl implements ClientMapper {

    @Override
    public ClientResponseDto toResponseDto(Client client) {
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

    @Override
    public Client toEntity(ClientCreateDto createDto) {
        if ( createDto == null ) {
            return null;
        }

        Client client = new Client();

        client.setName( createDto.name() );
        client.setPhone( createDto.phone() );

        return client;
    }

    @Override
    public void updateEntityFromDto(ClientUpdateDto updateDto, Client client) {
        if ( updateDto == null ) {
            return;
        }

        if ( updateDto.name() != null ) {
            client.setName( updateDto.name() );
        }
        if ( updateDto.phone() != null ) {
            client.setPhone( updateDto.phone() );
        }
    }

    @Override
    public List<ClientResponseDto> toResponseDtoList(List<Client> products) {
        if ( products == null ) {
            return null;
        }

        List<ClientResponseDto> list = new ArrayList<ClientResponseDto>( products.size() );
        for ( Client client : products ) {
            list.add( toResponseDto( client ) );
        }

        return list;
    }

    @Override
    public List<Client> toEntityList(List<ClientCreateDto> createDtos) {
        if ( createDtos == null ) {
            return null;
        }

        List<Client> list = new ArrayList<Client>( createDtos.size() );
        for ( ClientCreateDto clientCreateDto : createDtos ) {
            list.add( toEntity( clientCreateDto ) );
        }

        return list;
    }
}
