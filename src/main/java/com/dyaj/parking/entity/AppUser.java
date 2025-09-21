package com.dyaj.parking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String name;

    public AppUser(String email, String name) {
        this.email = email;
        this.name = name;
    }

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER; // Default role

    public enum Role {
        USER, ADMIN
    }

}
