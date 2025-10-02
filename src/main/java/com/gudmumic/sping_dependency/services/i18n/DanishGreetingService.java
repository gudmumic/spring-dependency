package com.gudmumic.sping_dependency.services.i18n;

import com.gudmumic.sping_dependency.services.GreetingService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"DEN", "default"})
@Service("languageService")
public class DanishGreetingService implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hej fra smukke Danmark :-)";
    }
}
