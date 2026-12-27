package com.example.expence_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="user")
public class User {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;
    private String name;
    @Column(unique = true,nullable = false)
    private String email;
    private String password;
    private LocalDateTime createdAt;
}
