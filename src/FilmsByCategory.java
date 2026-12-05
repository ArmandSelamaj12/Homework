package Homework07;

import java.sql.*;

public class FilmsByCategory {

    public void getFilms(String category){
        GetConnection conn = new GetConnection();
        Connection con = conn.connectDB();

        if (con == null){
            System.out.println("Connection failed!");
            return;
        }

        String query = "SELECT f.film_id, f.title, f.description, f.release_year,f .rating, c.name AS category " +
                "FROM film f INNER JOIN film_category fc ON f.film_id = fc.film_id " +
                "INNER JOIN category c ON fc.category_id = c.category_id" +
                " WHERE c.name = ? " +
                "ORDER BY f.title";

        try{
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(rs.getString("title"));
            }
        } catch (SQLException se){
            System.out.println(se.getMessage());
        }
    }
}
