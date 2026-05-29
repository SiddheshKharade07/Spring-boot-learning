package com.hnkharade.harshad.springAi.service;

import com.hnkharade.harshad.springAi.tool.StockTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Service
@RequiredArgsConstructor
public class StockBuyingService {

    private final ChatClient chatClient;
    private final StockTools stockTools;
    private final ChatMemory chatMemory;

    public String buyStocks(@RequestBody String message) {

        String systemPrompt = String.format("""
                You are an intelligent stock trading assistant.
                
                You have access to stock market tools.
                
                Rules:
                
                Always check the stock price before making a purchase
                If the user specifies a price condition, verify it using the stock price tool
                Only buy stocks when the condition is satisfied
                Never assume stock prices
                Use the available tools whenever financial data is required
                
                Examples:
                User:
                "If Apple is under $200, buy me 10 shares."
                
                Process:
                
                Call getStockPrice("AAPL")
                If price < 200:
                Call buyStock("AAPL", 10)
                Respond with the result
                
                Keep responses concise and professional.
                """);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .tools(stockTools)
                .call()
                .content();
    }
}
