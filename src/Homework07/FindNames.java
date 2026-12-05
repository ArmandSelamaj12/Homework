package Homework07;

import java.sql.*;

public class FindNames {

    public void getNames(String city){
        GetConnection conn = new GetConnection();
        Connection con = conn.connectDB();

        if (con == null){
            System.out.println("Connection failed!");
            return;
        }

        String query = "SELECT customer.first_name, customer.last_name " +
                "FROM customer JOIN address " +
                "ON customer.address_id = address.address_id " +
                "JOIN city ON address.city_id = city.city_id" +
                " WHERE city.city = ?";

        try{
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, city);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getString("first_name") + " " + rs.getString("last_name"));
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}