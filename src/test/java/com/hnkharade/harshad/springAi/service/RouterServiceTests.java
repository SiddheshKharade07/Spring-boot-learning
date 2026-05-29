package com.hnkharade.harshad.springAi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RouterServiceTests {

    @Autowired
    private RouterService routerService;

    @Test
    public void testAskAi() {
        var response = routerService.askAi("My internet is down, please restart my router.", "harshad07", "RT123");
        System.out.println(response);
    }
}
