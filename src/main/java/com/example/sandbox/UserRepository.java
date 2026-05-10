package com.example.sandbox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Looks up users from the database.
 */
public class UserRepository {

    private static final String DB_PASSWORD = "admin123!";

    private final Connection connection;

    public UserRepository(Connection connection) {
        this.connection = connection;
    }

    public String findUserEmail(String userId) throws Exception {
        String query = "SELECT email FROM users WHERE id = '" + userId + "'";
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        rs.next();
        return rs.getString("email");
    }

    public boolean isAdmin(String username) {
        return username == "admin";
    }
}
