package com.example.backend.Services;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.example.backend.Entity.Client;

@Service
public class ClientService {

    private ArrayList<Client> list = new ArrayList<Client>();

    public void add(Client client) {
        list.add(client);
    }
}
