package com.example.expence_tracker.service;

import com.example.expence_tracker.entity.User;
import com.example.expence_tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;

    public User saveuser(User user) {
        return userRepo.save(user);
    }

    public List<User> saveall(List<User> user){
        return userRepo.saveAll(user);
    }

    public List<User> fetch() {
        return userRepo.findAll();
    }

    public User fetchbyid(Integer id) {
        return userRepo.findById(id).orElse(null);
    }

    public User update(Integer id, User user) {
        User user1=userRepo.findById(id).orElse(null);
        if(user1 !=null)
        {
            user1.setName(user.getName());
            user1.setEmail(user.getEmail());
            user1.setPassword(user.getPassword());
            user1.setCreatedAt(user.getCreatedAt());
            return userRepo.save(user1);
        }
        return null;
    }

    public void delete(Integer id) {
        userRepo.deleteById(id);
    }
}