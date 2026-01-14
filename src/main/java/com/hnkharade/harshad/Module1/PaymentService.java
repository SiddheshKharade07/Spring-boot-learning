package com.hnkharade.harshad.Module1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


@Component
public class PaymentService {
    void pay() {
        System.out.println("Paying...");
    }

    @PostConstruct
    void afterInit() {
        System.out.println("This is PostConstruct method");
    }

    @PreDestroy
    void beforeDestroy() {
        System.out.println("PaymentService Bean has been destroyed.");
    }

}
