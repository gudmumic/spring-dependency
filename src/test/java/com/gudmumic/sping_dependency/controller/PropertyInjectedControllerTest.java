package com.gudmumic.sping_dependency.controller;

import com.gudmumic.sping_dependency.services.GreetingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class PropertyInjectedControllerTest {

    @Autowired
    PropertyInjectedController propertyInjectedController;

    @Qualifier("greetingServicePropertyInjected")
    @Test
    void sayHello() {
        System.out.println(propertyInjectedController.sayHello());
    }
}