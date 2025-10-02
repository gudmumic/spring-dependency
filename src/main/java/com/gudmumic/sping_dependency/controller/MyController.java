package com.gudmumic.sping_dependency.controller;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.stereotype.Controller;

@Controller
public class MyController {

    private final GreetingService greetingService;

    public MyController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String sayHello() {
        System.out.println("Inside MyController");

        return greetingService.sayGreeting();
    }
}
