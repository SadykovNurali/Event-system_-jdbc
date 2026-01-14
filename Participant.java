public class Participant extends Person {
    private int age;

    public Participant(String name, int age) {
        super(name);
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String getRole() {
        return "Participant";
    }

    @Override
    public String toString() {
        return "Participant{name='" + getName() +
                "', age=" + age + "}";
    }
}
