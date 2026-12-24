package com.springrest.blitz.User.Model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "user_Id")
    private Integer id;

    @Column(name = "username",nullable = false,unique = true)
    private String username;

    @NonNull
    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "role",nullable = false)
    private Role role = Role.USER;

    @Column(name = "email",nullable = false , unique = true)
    private String email;

    @Column(name = "phone",nullable = false , unique = true)
    private String phonenumber;

    @Column(name = "password",nullable = false)
    private String password;
}
