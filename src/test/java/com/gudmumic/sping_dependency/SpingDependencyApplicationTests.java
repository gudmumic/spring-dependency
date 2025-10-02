package com.gudmumic.sping_dependency;

import com.gudmumic.sping_dependency.controller.MyController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class SpingDependencyApplicationTests {
    @Autowired
    ApplicationContext applicationContext;

    @Autowired
    MyController testController;

    @Test
    void testAutowiredOfController() {
        System.out.println(testController.sayHello());
    }

    @Test
    void testGetControllerFromContext() {
        MyController controller = applicationContext.getBean(MyController.class);

        System.out.println(controller.sayHello());
    }

    @Test
	void contextLoads() {
	}

}
