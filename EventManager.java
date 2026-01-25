package com.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EventManager {
    private List<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        events.add(event);
    }

    public Event searchByName(String name) {
        for (Event e : events) {
            if (e.getName().equalsIgnoreCase(name)) {
                return e;
            }
        }
        return null;
    }

    public List<Event> filterByOrganizer(String organizerName) {
        List<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getOrganizer().getName()
                    .equalsIgnoreCase(organizerName)) {
                result.add(e);
            }
        }
        return result;
    }

    public void sortByDate() {
        events.sort(Comparator.comparing(Event::getDate));
    }

    public void printAll() {
        for (Event e : events) {
            System.out.println(e);
        }
    }
}
