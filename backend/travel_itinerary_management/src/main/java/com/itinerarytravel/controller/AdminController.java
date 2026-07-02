package com.itinerarytravel.controller;

import com.itinerarytravel.model.User;
import com.itinerarytravel.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService service;

    @GetMapping("/users")
    public List<User> getUsers(){

        return service.getAllUsers();
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(
            @PathVariable Long id){

        service.removeUser(id);
    }

}