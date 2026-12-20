package com.example.appSpring_boot.models;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String userName;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, length = 100)
    private String email;

    public Usuario(String userName,String email, String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
    }
}
