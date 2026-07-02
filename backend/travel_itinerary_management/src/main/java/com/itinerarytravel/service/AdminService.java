package com.itinerarytravel.service;

import com.itinerarytravel.model.User;

import java.util.List;

public interface AdminService {

    List<User> getAllUsers();

    void removeUser(Long id);

}