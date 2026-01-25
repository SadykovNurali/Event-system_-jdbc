package com.example;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/events")
public class EventController {
    @GetMapping("/test")
    public String test() {
        return "Сервер видит контроллер!";
    }

    private final EventDB dao;

    public EventController(EventDB dao) {
        this.dao = dao;
    }

    @GetMapping
    public List<Event> getEvents() {
        return dao.findAll();
    }
}