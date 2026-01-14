import java.sql.*;
import java.time.LocalDate;

public class EventDB {
// crud
    // CREATE
    public void addEvent(String name, LocalDate date, int organizerId) {
        String sql = "INSERT INTO events (name, date, organizer_id) VALUES (?, ?, ?)";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDate(2, Date.valueOf(date));
            ps.setInt(3, organizerId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // read
    public void showEvents() {
        String sql =
                "SELECT e.name, e.date, o.name AS organizer " +
                        "FROM events e JOIN organizers o ON e.organizer_id = o.id";

        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("name") + " | " +
                                rs.getDate("date").toLocalDate() + " | " + // optional
                                rs.getString("organizer")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
