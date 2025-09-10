package demo;
import java.sql.*;
public class booking {
    public void bookTicket(int passengerId, int flightId, int seats) throws SQLException {
        String check = "select seats from flight where flight_id=?";
        String updateFlight = "update flight set seats=seats-? where flight_id=?";
        String insertBooking = "insert into booking(passenger_id, flight_id, seats_booked) values(?,?,?)";
        try (Connection con = DB1.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps = con.prepareStatement(check)) {
                ps.setInt(1, flightId);
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) >= seats) {
                    try (PreparedStatement ps2 = con.prepareStatement(updateFlight);
                         PreparedStatement ps3 = con.prepareStatement(insertBooking)) {
                        ps2.setInt(1, seats);
                        ps2.setInt(2, flightId);
                        ps2.executeUpdate();

                        ps3.setInt(1, passengerId);
                        ps3.setInt(2, flightId);
                        ps3.setInt(3, seats);
                        ps3.executeUpdate();

                        con.commit();
                        System.out.println("Booking successful!");
                    }
                } else {
                    System.out.println("Not enough seats!");
                    con.rollback();
                }
            }
        }
    }

    public void viewBookings(int passengerId) throws SQLException {
        String sql = "select b.booking_id, f.source, f.destination, b.seats_booked from booking b join flight f on b.flight_id=f.flight_id where passenger_id=?";
        try (Connection con = DB1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("BookingID: " + rs.getInt(1) + " Route: " + rs.getString(2) + " -> " + rs.getString(3) + " Seats: " + rs.getInt(4));
            }
        }
    }
}
