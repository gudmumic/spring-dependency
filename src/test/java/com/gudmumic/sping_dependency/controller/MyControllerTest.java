package com.gudmumic.sping_dependency.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MyControllerTest {

    @Autowired
    MyController testController;

    @Test
    void sayHello() {

        System.out.println(testController.sayHello());
    }
}