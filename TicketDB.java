package com.example;

public class TicketDB {

    private int id;
    private int eventId;
    private int participantId;
    private int price;
    private String purchaseDate;

    public TicketDB() {
    }

    public TicketDB(int eventId, int participantId, int price) {
        this.eventId = eventId;
        this.participantId = participantId;
        this.price = price;
    }

    public TicketDB(int id, int eventId, int participantId, int price, String purchaseDate) {
        this.id = id;
        this.eventId = eventId;
        this.participantId = participantId;
        this.price = price;
        this.purchaseDate = purchaseDate;
    }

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
