package com.NaturalFoodOrder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.NaturalFoodOrder.dbUtil.DBConnection;
import com.NaturalFoodOrder.model.User;

public class UserDAOImpl implements UserDAO {

    // Database connection object
    private Connection con;

    // Constructor
    public UserDAOImpl() {
        con = DBConnection.getConnection();
    }

    // ===========================
    // Register New User
    // ===========================
    @Override
    public boolean addUser(User user) {

        String query = "INSERT INTO users(full_name, email, phone, password, address) VALUES (?, ?, ?, ?, ?)";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhone());
            pstmt.setString(4, user.getPassword());
            pstmt.setString(5, user.getAddress());

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ===========================
    // Login User
    // ===========================
    @Override
    public User loginUser(String email, String password) {

        User user = null;

        String query = "SELECT * FROM users WHERE email = ? AND password = ?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPhone(rs.getString("phone"));
                user.setPassword(rs.getString("password"));
                user.setAddress(rs.getString("address"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

}