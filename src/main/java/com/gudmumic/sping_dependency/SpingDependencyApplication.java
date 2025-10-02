package com.gudmumic.sping_dependency;

import com.gudmumic.sping_dependency.controller.MyController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class SpingDependencyApplication {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(SpingDependencyApplication.class, args);

        MyController controller = ctx.getBean(MyController.class);

        System.out.println("Inside main() with args = " + Arrays.toString(args));
        System.out.println(controller.sayHello());
    }

}
