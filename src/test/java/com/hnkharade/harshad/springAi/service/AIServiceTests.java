package com.hnkharade.harshad.springAi.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class AIServiceTests {

    @Autowired
    private AIService aiService;

    @Test
    public void testGetJoke() {
        var response = aiService.getJoke("monkey");
        System.out.println(response);
    }


    @Test
    public void testEmbedText() {
        var embed = aiService.getEmbeddings("This is the big text here");
        System.out.println("length: " + embed.length);
        for(float e: embed) {
            System.out.print(e + " ");
        }
    }

    @Test
    public void testStoreData() {
        aiService.ingestDataToVectorStore();
    }

    @Test
    public void testSimilaritySearch() {
        var response = aiService.similaritySearch("A team of people travel to black hole");
        for(var doc: response) {
            System.out.println(doc.toString());
        }
    }

}
