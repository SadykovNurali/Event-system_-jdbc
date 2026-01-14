import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // DB connection test
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Database connection successful!");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Organizer objects
        Organizer org1 = new Organizer("Ministry of Digital Development", "87007778899");
        Organizer org2 = new Organizer("NNEF", "87771112233");
        Organizer org3 = new Organizer("Gakku", "87051112121");

        // Participant objects
        Participant p1 = new Participant("Nurali", 18);
        Participant p2 = new Participant("Ilyas", 18);

        // Polymorphism
        Person person1 = org1;
        Person person2 = p1;

        System.out.println(person1);
        System.out.println(person2);

        // Events
        Event event1 = new Event(
                "Digital Bridge",
                LocalDate.of(2025, 10, 2),
                org1
        );

        Event event2 = new Event(
                "IT FEST",
                LocalDate.of(2025, 12, 5),
                org2
        );

        Event event3 = new Event(
                "Music Fest",
                LocalDate.of(2025, 7, 6),
                org3
        );

        // Event manager
        EventManager manager = new EventManager();
        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        System.out.println("\nAll events:");
        manager.printAll();

        System.out.println("\nSearch event:");
        System.out.println(manager.searchByName("IT FEST"));

        System.out.println("\nFilter by organizer Gakku:");
        manager.filterByOrganizer("Gakku")
                .forEach(System.out::println);

        System.out.println("\nSorted by date:");
        manager.sortByDate();
        manager.printAll();

        // equals() test
        System.out.println("\nEquals test:");
        Event e4 = new Event(
                "Digital Bridge",
                LocalDate.of(2025, 10, 2),
                org2
        );
        System.out.println(event1.equals(e4)); // true

    //дата

        Ticket ticket1 = new Ticket(1, 1, 5000);
        Ticket ticket2 = new Ticket(2, 2, 7000);

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "INSERT INTO tickets (event_id, participant_id, price) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            // Ticket 1
            pst.setInt(1, ticket1.getEventId());
            pst.setInt(2, ticket1.getParticipantId());
            pst.setInt(3, ticket1.getPrice());
            pst.executeUpdate();

            // Ticket 2
            pst.setInt(1, ticket2.getEventId());
            pst.setInt(2, ticket2.getParticipantId());
            pst.setInt(3, ticket2.getPrice());
            pst.executeUpdate();


        } catch (SQLException e) {
            System.out.println("❌ Error while adding tickets");
            e.printStackTrace();
        }
    }
}
