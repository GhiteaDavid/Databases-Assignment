package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class  DataBase{
    public Connection getConnection(){
        String url = "jdbc:postgresql://localhost:5432/postgres?user=postgres&password=mysecretpassword";
        try {
            return DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}