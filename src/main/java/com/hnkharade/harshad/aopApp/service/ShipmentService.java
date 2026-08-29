package com.hnkharade.harshad.aopApp.service;

public interface ShipmentService {

    String orderPackage(Long orderId);

    String trackPackage(Long orderId);
}
