package com.example.backend.Controllers;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.*;

import com.example.backend.Entity.Client;



@RestController
public class ClientController {
    
    @GetMapping("/api/client/create")
    public void create() {

        return ;
    }
    @GetMapping("/api/client/list")
    public ArrayList<Client> list() {
        ArrayList<Client> clients = new ArrayList<Client>();
        // clients.add(new Client(0, "Same content"));
        // clients.add(new Client(1, "Same content"));
        return clients;
    }
}
