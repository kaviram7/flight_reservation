package demo;
import java.sql.*;

public class airline1 {
    public void addAirline(String name) throws SQLException {
        String sql = "insert into airline(name) values(?)";
        try (Connection con = DB1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.executeUpdate();
            System.out.println("Airline added successfully!");
        }
    }
}
