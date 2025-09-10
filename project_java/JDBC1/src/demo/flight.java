package demo;
import java.sql.*;

public class flight {
    public void addFlight(int airlineId, String source, String dest, int seats) throws SQLException {
        String sql = "insert into flight(airline_id, source, destination, seats) values(?,?,?,?)";
        try (Connection con = DB1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, airlineId);
            ps.setString(2, source);
            ps.setString(3, dest);
            ps.setInt(4, seats);
            ps.executeUpdate();
            System.out.println("Flight added successfully!");
        }
    }

    public void searchFlights(String src, String dest) throws SQLException {
        String sql = "select f.flight_id, a.name, f.seats from flight f join airline a on f.airline_id=a.airline_id where source=? and destination=?";
        try (Connection con = DB1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, src);
            ps.setString(2, dest);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Flight: " + rs.getInt(1) + " Airline: " + rs.getString(2) + " Seats: " + rs.getInt(3));
            }
        }
    }
}
