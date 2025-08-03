package com.example.spring_6_di.controllers;

import com.example.spring_6_di.services.GreetingServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ConstructorInjectionControllerTest {

    @Autowired
    ConstructorInjectionController constructorInjectionController;

    @Test
    void giveGreeting() {
        constructorInjectionController.giveGreeting();
    }
}