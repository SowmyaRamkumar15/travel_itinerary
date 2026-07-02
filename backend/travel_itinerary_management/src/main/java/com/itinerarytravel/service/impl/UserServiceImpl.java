package com.itinerarytravel.service.impl;

import com.itinerarytravel.model.User;
import com.itinerarytravel.repository.UserRepository;
import com.itinerarytravel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl
        implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> getUserByEmail(
            String email) {

        return userRepository
                .findByEmail(email);
    }

    @Override
    public User updateUser(
            Long id,
            User updatedUser) {

        User user =
                userRepository.findById(id)
                .orElseThrow(() ->
                new RuntimeException(
                "User not found"));

        user.setFirstName(
                updatedUser.getFirstName());

        user.setLastName(
                updatedUser.getLastName());

        user.setPhoneNumber(
                updatedUser.getPhoneNumber());

        user.setEmail(
                updatedUser.getEmail());

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {

        userRepository.deleteById(id);

    }

}