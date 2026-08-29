package com.hnkharade.harshad.aopApp.service.impl;

import com.hnkharade.harshad.aopApp.aspects.MyLogging;
import com.hnkharade.harshad.aopApp.service.ShipmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class ShipmentServiceImpl implements ShipmentService {

    @Override
    @MyLogging
    public String orderPackage(Long orderId) {
        try {
            log.info("Processing the order...");
            Thread.sleep(2000);
        } catch (Exception exception) {
            log.error("error occurred when processing the order", exception);
        }

        return "order has been processed successfully, orderId: " + orderId;
    }

    @Override
    @Transactional
    public String trackPackage(Long orderId) {
        try {
            log.info("Tracking the order...");
            Thread.sleep(500);
            throw new RuntimeException("Exception occur during trackPackage");
        } catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }
}
