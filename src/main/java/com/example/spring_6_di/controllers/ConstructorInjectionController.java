package com.example.spring_6_di.controllers;

import com.example.spring_6_di.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ConstructorInjectionController {
    private final GreetingService greetingService;

    @Autowired
    public ConstructorInjectionController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    void giveGreeting() {
        System.out.println(greetingService.sayGreeting());
    }
}
