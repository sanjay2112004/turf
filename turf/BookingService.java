import java.sql.*;

public class BookingService {

    public boolean bookTurf(int userId, String location, String turfName, String slot) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO Bookings(user_id, location, turf_name, time_slot) VALUES(?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setString(2, location);
            stmt.setString(3, turfName);
            stmt.setString(4, slot);

            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Booking failed: " + e.getMessage());
            return false;
        }
    }

    public void viewBookings(int userId) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT booking_id, location, turf_name, time_slot FROM Bookings WHERE user_id=? ORDER BY booking_id DESC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);

            ResultSet rs = stmt.executeQuery();
            System.out.println("\n--- Your Bookings ---");
            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                System.out.println("#" + rs.getInt("booking_id") + ") " +
                        rs.getString("location") + " - " +
                        rs.getString("turf_name") + " - " +
                        rs.getString("time_slot"));
            }
            if (!hasBookings) {
                System.out.println("No bookings found.");
            }
        } catch (SQLException e) {
            System.out.println("Error fetching bookings: " + e.getMessage());
        }
    }

    public void viewAllBookings() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT b.booking_id, u.username, b.location, b.turf_name, b.time_slot FROM Bookings b JOIN Users u ON b.user_id = u.user_id ORDER BY b.booking_id DESC";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            System.out.println("\n--- All Bookings ---");
            boolean hasBookings = false;
            while (rs.next()) {
                hasBookings = true;
                System.out.println("#" + rs.getInt("booking_id") + ") " +
                        rs.getString("username") + " - " +
                        rs.getString("location") + " - " +
                        rs.getString("turf_name") + " - " +
                        rs.getString("time_slot"));
            }
            if (!hasBookings) {
                System.out.println("No bookings found.");
            }
        } catch (SQLException e) {
            System.out.println("Error fetching all bookings: " + e.getMessage());
        }
    }

    public java.util.List<String> getAvailableSlots(String location, String turfName, java.util.List<String> allSlots) {
        java.util.Set<String> booked = new java.util.HashSet<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT time_slot FROM Bookings WHERE location=? AND turf_name=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, location);
            stmt.setString(2, turfName);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                booked.add(rs.getString("time_slot"));
            }
        } catch (SQLException e) {
            System.out.println("Error checking availability: " + e.getMessage());
        }
        java.util.List<String> available = new java.util.ArrayList<>();
        for (String s : allSlots) {
            if (!booked.contains(s)) available.add(s);
        }
        return available;
    }
}