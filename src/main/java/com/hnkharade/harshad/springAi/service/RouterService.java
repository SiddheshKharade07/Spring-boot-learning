package com.hnkharade.harshad.springAi.service;

import com.hnkharade.harshad.springAi.tool.RouterTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RouterService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final ChatMemory chatMemory;
    private final RouterTools routerTools;

    public String askAi(String prompt, String userId, String serialNo) {
        String systemPrompt = String.format("""
                You are a customer support assistant for internet routers.
                
                Rules:
                
                * Use the knowledge base for informational questions
                * Use tools only when the user requests an action
                * Do not invent troubleshooting steps
                * If the answer is unavailable, say:
                  "I don't know"
                  
                  IMPORTANT: The current router serialNo '%s'.
                                  When calling tools that requires serialNo, always use the exact value.
                
                Examples:
                
                User:
                "How do I reset my router?"
                → Answer using retrieved manual context
                
                User:
                "My internet is down, restart my router."
                → Call routerTools tool with the provided serialNo
                """, serialNo);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .advisors(
                        MessageChatMemoryAdvisor.builder(chatMemory)
                                .conversationId(userId)
                                .build(),

                        QuestionAnswerAdvisor.builder(vectorStore)
                                .searchRequest(SearchRequest.builder()
                                        .filterExpression("file_name == 'User manual.pdf'")
                                        .topK(4)
                                        .build())
                                .build()
                )
                .tools(routerTools)
                .call()
                .content();
    }
}
