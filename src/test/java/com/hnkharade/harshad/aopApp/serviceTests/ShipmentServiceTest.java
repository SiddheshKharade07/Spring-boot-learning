package com.hnkharade.harshad.aopApp.serviceTests;

import com.hnkharade.harshad.aopApp.service.ShipmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ShipmentServiceTest {

    @Autowired
    private ShipmentService service;

    @Test
    public void testOrderPackage() {
        String response = service.orderPackage(-1L);
    }

    @Test
    public void testTrackPackage() {
        service.trackPackage(1L);
    }
}
