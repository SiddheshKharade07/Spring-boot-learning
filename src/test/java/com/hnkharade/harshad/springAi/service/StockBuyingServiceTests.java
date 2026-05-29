package com.hnkharade.harshad.springAi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StockBuyingServiceTests {

    @Autowired
    private StockBuyingService stockBuyingService;

    @Test
    void buyStockTest() {
        var response = stockBuyingService.buyStocks("Buy me 20 stocks of Infosys and also let me know the total purchase.");
    }
}
