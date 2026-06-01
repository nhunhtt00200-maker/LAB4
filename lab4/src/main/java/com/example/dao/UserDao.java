package com.example.dao;

import com.example.model.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// CREATE TABLE users (
//     id INT IDENTITY(1,1) PRIMARY KEY,
//     ho_ten NVARCHAR(100) NOT NULL,
//     email VARCHAR(100) NOT NULL UNIQUE,
//     tuoi INT,
//     gioi_tinh NVARCHAR(10),
//     chuyen_nganh NVARCHAR(100)
// );

public class UserDao {

    private final String jdbcURL = "jdbc:sqlserver://localhost:1433;databaseName=UserRegistrationDB;encrypt=true;trustServerCertificate=true;";
    private final String jdbcUsername = "sa"; 
    private final String jdbcPassword = "123456"; 

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public boolean insertUser(User user) {

        String sql = "INSERT INTO users (ho_ten, email, tuoi, gioi_tinh, chuyen_nganh) VALUES (?, ?, ?, ?, ?)";
        boolean rowInserted = false;
        
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, user.getHoTen());
            statement.setString(2, user.getEmail());
            statement.setInt(3, user.getTuoi());
            statement.setString(4, user.getGioiTinh());
            statement.setString(5, user.getChuyenNganh());

            rowInserted = statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowInserted;
    }


    public boolean updateUser(User user) {
        String sql = "UPDATE users SET ho_ten = ?, email = ?, tuoi = ?, gioi_tinh = ?, chuyen_nganh = ? WHERE id = ?";
        boolean rowUpdated = false;
        
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, user.getHoTen());
            statement.setString(2, user.getEmail());
            statement.setInt(3, user.getTuoi());
            statement.setString(4, user.getGioiTinh());
            statement.setString(5, user.getChuyenNganh());
            statement.setInt(6, user.getId());

            rowUpdated = statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowUpdated;
    }

    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        boolean rowDeleted = false;
        
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowDeleted;
    }

}
