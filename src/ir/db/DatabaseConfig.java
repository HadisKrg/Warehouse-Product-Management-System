package ir.db;

import ir.exception.DatabaseConnectionException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String url= "jdbc:postgresql://localhost:5432/product";
    private static final String password="4938";
    private static final String username="postgres";

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(url,username,password);
        }catch (SQLException e){
            throw new DatabaseConnectionException("Database connection failed:",e);
        }
    }

}
