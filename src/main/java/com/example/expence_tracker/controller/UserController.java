package com.example.expence_tracker.controller;

import com.example.expence_tracker.entity.User;
import com.example.expence_tracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
 @Autowired
    UserService userService;

 @PostMapping("/insert")
    public User saveuser(@RequestBody User user)
 {
     return userService.saveuser(user);
 }

 @PostMapping("/insertall")
 public List<User> saveall(@RequestBody List<User> user)
 {
     return userService.saveall(user);
 }
 @GetMapping("/fetch")
 public List<User> fetch(){
     return userService.fetch();
 }
 @GetMapping("/fetchbyid/{id}")
 public User fetchbyid(@PathVariable Integer id){
     return userService.fetchbyid(id);
 }
 @PutMapping("update/{id}")
 public User update(@PathVariable Integer id,@RequestBody User user){
     return userService.update(id,user);

 }
 @DeleteMapping("/delete/{id}")
 public void delete(@PathVariable Integer id){
     userService.delete(id);
 }
}


