public class Ticket {

    private int id;
    private int eventId;
    private int participantId;
    private int price;
    private String purchaseDate; // можно LocalDate позже

    // 🔹 Пустой конструктор (нужен для JDBC)
    public Ticket() {
    }

    // 🔹 Конструктор без id (для INSERT)
    public Ticket(int eventId, int participantId, int price) {
        this.eventId = eventId;
        this.participantId = participantId;
        this.price = price;
    }

    // 🔹 Конструктор со всеми полями
    public Ticket(int id, int eventId, int participantId, int price, String purchaseDate) {
        this.id = id;
        this.eventId = eventId;
        this.participantId = participantId;
        this.price = price;
        this.purchaseDate = purchaseDate;
    }

    // 🔹 Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public int getParticipantId() {
        return participantId;
    }

    public void setParticipantId(int participantId) {
        this.participantId = participantId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", eventId=" + eventId +
                ", participantId=" + participantId +
                ", price=" + price +
                ", purchaseDate='" + purchaseDate + '\'' +
                '}';
    }
}
