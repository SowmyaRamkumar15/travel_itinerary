package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.User;
import com.itinerarytravel.repository.UserRepository;
import com.itinerarytravel.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl
implements AdminService{

    @Autowired
    private UserRepository repository;

    @Override
    public List<User> getAllUsers(){

        return repository.findAll();

    }

    @Override
    public void removeUser(Long id){

        repository.deleteById(id);

    }

}