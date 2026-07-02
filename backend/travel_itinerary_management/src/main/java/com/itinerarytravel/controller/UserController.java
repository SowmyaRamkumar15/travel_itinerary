package com.itinerarytravel.controller;

import com.itinerarytravel.model.User;
import com.itinerarytravel.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User createUser(
            @RequestBody User user){

        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers(){

        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(
            @PathVariable Long id){

        return service.getUserById(id)
                .orElse(null);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user){

        return service.updateUser(
                id,user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(
            @PathVariable Long id){

        service.deleteUser(id);
    }

}