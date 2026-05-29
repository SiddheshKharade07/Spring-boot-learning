package com.hnkharade.harshad.springAi.controller;

import com.hnkharade.harshad.springAi.dto.Poem;
import com.hnkharade.harshad.springAi.service.AIService;
import com.hnkharade.harshad.springAi.service.RAGService;
import com.hnkharade.harshad.springAi.tool.FlightBookingTools;
import com.hnkharade.harshad.springAi.tool.TravellingTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;
    private final AIService aiService;
    private final RAGService ragService;
    private final TravellingTools travellingTools;
    private final FlightBookingTools flightBookingTools;

    @PostMapping("/chat")
    public String chat(@RequestBody String message, @RequestParam String userId) {

        String systemPrompt = String.format("""
                You are a friendly flight booking assistant.
                Use the available tools to create, view, and update bookings.
                Always confirm actions with the user when possible.
                
                IMPORTANT: The current user's ID id '%s'.
                When calling tools that requires userId, always use the exact value.
                """, userId);

        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .tools(travellingTools, flightBookingTools)
                .advisors(
                        MessageChatMemoryAdvisor.builder(chatMemory)
                                .conversationId(userId)
                                .build()
                )
                .call()
                .content();
    }

    @PostMapping("/poem")
    public Poem getPoem(@RequestParam String topic, @RequestParam String language) {
        return aiService.getPoem(topic, language);
    }

    @PostMapping("/match-vibe")
    public String getSongSuggestion(@RequestParam String feelings) {
        return ragService.matchVibe(feelings);
    }

    @PostMapping("/employee")
    public String askQuery(@RequestParam String question) {
        return ragService.askAI(question);
    }
}
