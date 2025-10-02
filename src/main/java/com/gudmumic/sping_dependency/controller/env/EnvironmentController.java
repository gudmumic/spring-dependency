package com.gudmumic.sping_dependency.controller.env;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

@Controller
public class EnvironmentController {

    private final GreetingService greetingService;

    public EnvironmentController(@Qualifier("environmentService") GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String sayHello() {
        System.out.println("Environment Controller");
        return greetingService.sayGreeting();
    }
}
