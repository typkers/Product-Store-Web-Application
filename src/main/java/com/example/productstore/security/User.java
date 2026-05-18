package com.example.productstore.security;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="user_name", unique = true, nullable = false)
    private String userName;

    @Column(nullable = false)
    private String password;

    private boolean active;

    @Column(nullable = false)
    private String roles;

}

