package demo;
import java.util.*;
import java.sql.*;
public class main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        airline1 airlineDAO = new airline1();
        flight flightDAO = new flight();
        passenger passengerDAO = new passenger();
        booking bookingDAO = new booking();
        while (true) {
            System.out.println("\nFlight Reservation System");
            System.out.println("1. Add Airline");
            System.out.println("2. Add Flight");
            System.out.println("3. Add Passenger");
            System.out.println("4. Search Flights");
            System.out.println("5. Book Ticket");
            System.out.println("6. View Bookings");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Airline Name: ");
                    airlineDAO.addAirline(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Enter Airline ID: ");
                    int aid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();
                    System.out.print("Enter Destination: ");
                    String dst = sc.nextLine();
                    System.out.print("Enter Seats: ");
                    int seats = sc.nextInt();
                    flightDAO.addFlight(aid, src, dst, seats);
                }
                case 3 -> {
                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Passenger Email: ");
                    String email = sc.nextLine();
                    passengerDAO.addPassenger(name, email);
                }
                case 4 -> {
                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();
                    System.out.print("Enter Destination: ");
                    String dst = sc.nextLine();
                    flightDAO.searchFlights(src, dst);
                }
                case 5 -> {
                    System.out.print("Enter Passenger ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter Flight ID: ");
                    int fid = sc.nextInt();
                    System.out.print("Enter Seats: ");
                    int s = sc.nextInt();
                    bookingDAO.bookTicket(pid, fid, s);
                }
                case 6 -> {
                    System.out.print("Enter Passenger ID: ");
                    bookingDAO.viewBookings(sc.nextInt());
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
            }
        }
    }
}

