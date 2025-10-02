package com.gudmumic.sping_dependency.controller;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

@Controller
public class SetterInjectedController {

    private GreetingService greetingService;

    @Qualifier("setterGreetingBean")
    @Autowired
    public void setGreetingService(GreetingService service) {
        System.out.println("SetterInjectedController.setGreetingService");
        greetingService = service;
    }

    public String sayHello() {
        return greetingService.sayGreeting();
    }
}
