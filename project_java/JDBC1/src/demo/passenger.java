package demo;
import java.sql.*;

public class passenger {
    public void addPassenger(String name, String email) throws SQLException {
        String sql = "insert into passenger(name,email) values(?,?)";
        try (Connection con = DB1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("Passenger added successfully!");
        }
    }
}
