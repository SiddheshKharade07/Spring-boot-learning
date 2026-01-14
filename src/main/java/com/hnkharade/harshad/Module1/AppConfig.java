package com.hnkharade.harshad.Module1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
//    @Scope("prototype")
    PaymentService paymentService() {
        return new PaymentService();
    }

//    @Bean
//    Testing testing() {
//        System.out.println("Returned via appConfiguration using @Bean");
//
//        return new Testing();
//    }
}
