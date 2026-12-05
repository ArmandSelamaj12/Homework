package Homework07;

import java.sql.*;

public class FilmsByActor {

    public void searchActor(String firstName, String lastName){
        GetConnection conn = new GetConnection();
        Connection con = conn.connectDB();

        if (con == null){
            System.out.println("Connection failed!");
            return;
        }

        String query = "SELECT CONCAT(a.first_name, ' ', a.last_name) AS " +
                "actor_name, " +
                "f.title AS film_title " +
                "FROM actor a JOIN film_actor fa " +
                "ON a.actor_id = fa.actor_id " +
                "JOIN film f " +
                "ON fa.film_id = f.film_id " +
                "WHERE a.first_name = ? AND a.last_name = ? " +
                "ORDER BY f.title";

        try{
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getString("film_title"));
            }
        } catch(SQLException se){
            System.out.println(se.getMessage());
        }
    }
}
