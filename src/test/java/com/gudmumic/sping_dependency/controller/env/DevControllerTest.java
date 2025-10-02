package com.gudmumic.sping_dependency.controller.env;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DevControllerTest {

    @Autowired
    EnvironmentController controller;

    @Test
    void sayHello() {
        System.out.println(controller.sayHello());
    }

}