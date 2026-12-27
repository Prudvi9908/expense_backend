package com.example.expence_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Double amount;
    private String description;
    @ManyToOne
    @JoinColumn(name = "user_id")
   private User user;

    @ManyToOne
    @JoinColumn(name = "cat_id")
    private Category category;


}
