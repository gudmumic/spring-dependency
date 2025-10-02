package com.gudmumic.sping_dependency.services;

import org.springframework.stereotype.Service;

@Service
public class GreetingServiceImpl implements GreetingService {
    @Override
    public String sayGreeting() {
        return "Hello World from Inside Base Service";
    }
}
