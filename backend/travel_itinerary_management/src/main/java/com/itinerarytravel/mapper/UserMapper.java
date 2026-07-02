package com.itinerarytravel.mapper;

import com.itinerarytravel.dto.request.UserRequest;
import com.itinerarytravel.dto.response.UserResponse;
import com.itinerarytravel.model.User;

public class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(
            UserRequest request) {

        User user = new User();

        user.setFirstName(
                request.getFirstName());

        user.setLastName(
                request.getLastName());

        user.setEmail(
                request.getEmail());

        user.setPhoneNumber(
                request.getPhoneNumber());

        return user;
    }

    public static UserResponse toResponse(
            User user) {

        UserResponse response =
                new UserResponse();

        response.setId(
                user.getId());

        response.setUsername(
                user.getUsername());

        response.setFirstName(
                user.getFirstName());

        response.setLastName(
                user.getLastName());

        response.setEmail(
                user.getEmail());

        response.setPhoneNumber(
                user.getPhoneNumber());

        response.setRole(
                user.getRole().name());

        return response;
    }

}