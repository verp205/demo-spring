package com.ivan_naumenko.demospring;

import org.springframework.aop.support.AopUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class DemoSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(OrderService orderService,
                                    PaymentProperties properties) {

        System.out.println("Is AOP Proxy: " + AopUtils.isAopProxy(orderService));
        System.out.println("Is CGLIB Proxy: " + AopUtils.isCglibProxy(orderService));

        return args -> {
            orderService.processOrder(1500);

            try {
                orderService.processOrder(-1500);
            } catch (IllegalArgumentException e) {
                System.out.println("Исключение перехвачено");
            }
        };
    }

}
