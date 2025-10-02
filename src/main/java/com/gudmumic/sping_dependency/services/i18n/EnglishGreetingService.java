package com.gudmumic.sping_dependency.services.i18n;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("UK")
@Service("languageService")
public class EnglishGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hello World from UK";
    }
}
