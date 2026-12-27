package com.example.expence_tracker.repository;

import com.example.expence_tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
}
