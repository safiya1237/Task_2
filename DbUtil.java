package com.example.db; // Database Connection

import java.sql.Connection;
import java.sql.DriverManager;

public class DbUtil {
    public static final String URL = "jdbc:postgresql://localhost:5432/intership_day1";
    private static final String USER = "postgres";
    private static final String PASS = "newpassword123";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
