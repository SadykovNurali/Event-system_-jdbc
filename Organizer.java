public class Organizer extends Person {
    private String phone;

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
        return "Organizer";
    }

    @Override
    public String toString() {
        return "Organizer{name='" + getName() +
                "', phone='" + phone + "'}";
    }
}
