package com.gudmumic.sping_dependency.services.env;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("SAT")
@Service("environmentService")
public class SystemTestGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "This is for System Testing";
    }
}
