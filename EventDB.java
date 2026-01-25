package com.example;

import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EventDB {

    public List<Event> findAll() {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT e.name AS event_name, e.date, o.name AS org_name, o.phone AS org_phone " +
                "FROM events e LEFT JOIN organizers o ON e.organizer_id = o.id";

        try (Connection c = DatabaseConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String organizerName = rs.getString("org_name");
                String organizerPhone = rs.getString("org_phone");

                Organizer org = new Organizer(
                        organizerName != null ? organizerName : "Unknown",
                        organizerPhone != null ? organizerPhone : "No Phone"
                );

                events.add(new Event(
                        rs.getString("event_name"),
                        rs.getDate("date").toLocalDate(),
                        org
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }
}