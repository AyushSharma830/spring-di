package com.example.spring_6_di.services;

import org.springframework.stereotype.Service;

@Service
public class GreetingServiceImpl implements GreetingService {
    @Override
    public String sayGreeting() {
        return "Hi, Inside Greeting Service Impl";
    }
}
