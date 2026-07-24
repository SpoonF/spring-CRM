package com.example.backend.Entity;

public class Client {
    private static long count;
    private long id;
    private String name;
    private long balance;

    public Client() {
        count++;
        this.id = count;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public long getBalance() { return balance; }


    public Client setName(String name) { 
        this.name = name;
        return this; 
    }
    public Client setBalance(long balance) { 
        this.balance = balance;
        return this; 
    }



}
