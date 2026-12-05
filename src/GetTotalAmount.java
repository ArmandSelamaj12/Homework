package Homework07;

import java.sql.*;

public class GetTotalAmount{

    public void getCustomerTotalAmount(String firstName, String lastName) {
        GetConnection conn = new GetConnection();
        Connection con = conn.connectDB();

        if (con == null){
            System.out.println("Connection failed");
            return;
        }

        String query = "SELECT CONCAT(c.first_name, ' ', c.last_name) AS customer_name, " +
                "SUM(p.amount) AS total_amount_paid " +
                "FROM customer c JOIN payment p " +
                "ON c.customer_id = p.customer_id " +
                "WHERE c.first_name = ? AND c.last_name = ? " +
                "GROUP BY c.customer_id, c.first_name, c.last_name";

        try{
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println("Customer's " + rs.getString("customer_name") + " total amount is: " +
                        rs.getBigDecimal("total_amount_paid"));
            }
        } catch (SQLException se){
            System.out.println(se.getMessage());
        }
    }
}


