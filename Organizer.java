package com.example;

public class Organizer extends Person {
    private String phone;

    public Organizer() { super(""); }

    public Organizer(String name, String phone) {
        super(name);
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String getRole() {
        return "com.example.Organizer";
    }

    @Override
    public String toString() {
        return "com.example.Organizer{name='" + getName() +
                "', phone='" + phone + "'}";
    }
}
