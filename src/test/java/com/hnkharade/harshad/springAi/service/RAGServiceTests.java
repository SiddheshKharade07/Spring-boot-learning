package com.hnkharade.harshad.springAi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RAGServiceTests {

    @Autowired
    private RAGService ragService;

    @Test
    public void testAskAi() {
        var response = ragService.askAI("can't view the recording, video player is not working?");
        System.out.println(response);
    }

    @Test
    public void testIngest() {
        ragService.ingestPdfVectorStore();
    }

    @Test
    public void testAskAI() {
        String res = ragService.askAiWithAdvisors("Tell me something about MS Dhoni.", "siddhesh6378");
        System.out.println(res);
    }
}
