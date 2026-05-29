package com.hnkharade.harshad.springAi.tool;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StockTools {

    @Tool(
            name = "get_stock_price",
            description = "gets the stock price (e.g. Apple(AAPL) stock price is 200.0$)"
    )
    public double getStockPrice(String ticker) {

        if(ticker.equalsIgnoreCase("AAPL")) {
            return 150.0;
        }

        return 250.0;
    }

    @Tool(
            name = "buy_stock",
            description = "buy stock for the user on specified condition (e.g. buy stock if stock price is 100.0$)"
    )
    public String buyStock(String ticker, int quantity) {
        return "Bought " + quantity + " shares of " + ticker;
    }
}
