package com.example.backend.entity;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "user_")
public class User implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}