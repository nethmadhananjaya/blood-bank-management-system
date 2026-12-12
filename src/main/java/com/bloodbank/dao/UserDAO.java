package com.bloodbank.dao;

import com.bloodbank.model.User;
import com.bloodbank.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO implements IUserDAO {

    private static final String SELECT_BY_USERNAME =
            "SELECT id, username, password, role FROM users WHERE username = ?";

    private static final String INSERT_USER =
            "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

    @Override
    public User getUserByUsername(String username) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_USERNAME)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
                return null;
            }

        } catch (Exception e) {
            throw new Exception("Error fetching user by username: " + e.getMessage(), e);
        }
    }

    @Override
    public void addUser(User user) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_USER)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Error adding user: " + e.getMessage(), e);
        }
    }
}