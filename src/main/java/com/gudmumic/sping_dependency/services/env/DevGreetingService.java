package com.gudmumic.sping_dependency.services.env;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"DEV", "default"})
@Service("environmentService")
public class DevGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "This is for development";
    }
}
