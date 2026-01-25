package com.example;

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
        return "com.example.Participant";
    }

    @Override
    public String toString() {
        return "com.example.Participant{name='" + getName() +
                "', age=" + age + "}";
    }
}
