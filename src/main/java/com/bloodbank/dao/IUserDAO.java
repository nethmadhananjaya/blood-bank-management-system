package com.bloodbank.dao;

import com.bloodbank.model.User;

public interface IUserDAO {
    User getUserByUsername(String username) throws Exception;
    void addUser(User user) throws Exception;
}