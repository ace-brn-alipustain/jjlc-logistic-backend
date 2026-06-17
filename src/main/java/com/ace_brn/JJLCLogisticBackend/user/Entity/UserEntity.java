package com.ace_brn.JJLCLogisticBackend.user.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.Random;
import java.util.UUID;


@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private UUID userId;

    @Column(name = "email",nullable = false)
    private String email;

    @Column (name = "firstName",nullable = false)
    private String firstName;

    @Column (name = "lastName",nullable = false)
    private String lastName;

    @Column(name = "password",nullable = false)
    private String password;

    @Column(name = "age",nullable = false)
    private Integer age;


}
