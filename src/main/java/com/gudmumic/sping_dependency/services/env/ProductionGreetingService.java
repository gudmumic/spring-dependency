package com.gudmumic.sping_dependency.services.env;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("PROD")
@Service("environmentService")
public class ProductionGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "This is the PRODUCTION!!!";
    }
}
