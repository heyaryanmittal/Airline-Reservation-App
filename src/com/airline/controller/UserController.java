package com.airline.controller;

import com.airline.model.Role;
import com.airline.model.User;
import com.airline.service.UserService;

import java.sql.SQLException;

public class UserController {
    private UserService userService;

    public UserController() {
        this.userService = new UserService();
    }

    public User dataRegister(String username, String password, String email, Role role) {
        try {
            return userService.register(username, password, email, role);
        } catch (SQLException | IllegalArgumentException e) {
            System.err.println("Registration Error: " + e.getMessage());
            return null;
        }
    }

    public User login(String username, String password) {
        try {
            User user = userService.login(username, password);
            if (user == null) {
                System.out.println("Invalid username or password.");
            }
            return user;
        } catch (SQLException e) {
            System.err.println("Login Error: " + e.getMessage());
            return null;
        }
    }
}
