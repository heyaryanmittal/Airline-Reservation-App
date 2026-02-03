package com.airline.service;

import com.airline.dao.UserDAO;
import com.airline.model.Role;
import com.airline.model.User;

import java.sql.SQLException;

public class UserService {
    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public User register(String username, String password, String email, Role role) throws SQLException {
        // Basic validation
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Username and password cannot be empty");
        }

        User user = new User(username, password, email, role);
        return userDAO.registerUser(user);
    }

    public User login(String username, String password) throws SQLException {
        if (userDAO.validateCredentials(username, password)) {
            return userDAO.getUserByUsername(username);
        }
        return null;
    }
}
