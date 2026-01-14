import java.time.LocalDate;
import java.util.Objects;

public class Event {

    private String name;
    private LocalDate date;
    private Organizer organizer;

    public Event(String name, LocalDate date, Organizer organizer) {
        this.name = name;
        this.date = date;
        this.organizer = organizer;
    }

    // ✅ ВОТ ЭТОГО МЕТОДА НЕ ХВАТАЛО
    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public Organizer getOrganizer() {
        return organizer;
    }

    @Override
    public String toString() {
        return "Event{name='" + name +
                "', date=" + date +
                ", organizer=" + organizer.getName() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event)) return false;
        Event event = (Event) o;
        return Objects.equals(name, event.name) &&
                Objects.equals(date, event.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, date);
    }
}
