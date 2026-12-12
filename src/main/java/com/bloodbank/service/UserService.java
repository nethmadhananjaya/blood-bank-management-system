package com.bloodbank.service;

import com.bloodbank.dao.IUserDAO;
import com.bloodbank.dao.UserDAO;
import com.bloodbank.model.User;

public class UserService {
    private final IUserDAO userDAO = new UserDAO();

    public User login(String username, String password) throws Exception {
        User user = userDAO.getUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        throw new Exception("Invalid username or password");
    }

    public void register(User user) throws Exception {
        if (userDAO.getUserByUsername(user.getUsername()) != null) {
            throw new Exception("Username already exists");
        }
        userDAO.addUser(user);
    }
}