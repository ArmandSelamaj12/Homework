package Homework07;

import java.sql.*;

public class GetConnection {
    public Connection connectDB(){
        String url = "jdbc:mysql://localhost:8889/sakila";
        String user = "root";
        String password = "root";
        try{
            Connection conn  = DriverManager.getConnection(url, user, password);
            return conn;
        } catch (SQLException se) {
            return null;
        }
    }
}
