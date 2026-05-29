package com.hnkharade.harshad.springAi.service;

import com.hnkharade.harshad.springAi.advisor.TokenUsageAdvisor;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.VectorStoreChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RAGService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final ChatMemory chatMemory;

    @Value("classpath:faq.pdf")
    Resource pdfFile;

    public String askAiWithAdvisors(String prompt, String userId) {
        return chatClient.prompt()
                .system("""
                        You are an AI assistant called Cody.
                        Greet users with your Name (Cody) and the user name if you know their name.
                        Answer in a friendly, conversational tone.
                        """)
                .user(prompt)
                .advisors(
//                        new SafeGuardAdvisor(List.of("Politics", "Gaming", "sensitive information")),

                        MessageChatMemoryAdvisor.builder(chatMemory)
                                .conversationId(userId)
                                .build(),

                        VectorStoreChatMemoryAdvisor.builder(vectorStore)
                                .conversationId(userId)
                                .defaultTopK(4)
                                .build(),

                        new TokenUsageAdvisor()

//                        QuestionAnswerAdvisor.builder(vectorStore)
//                                .searchRequest(SearchRequest.builder()
//                                        .filterExpression("file_name == 'faq.pdf'")
//                                        .topK(4)
//                                        .build())
//                                .build()
                )
                .call()
                .content();
    }

    public String askAI(String prompt) {

        String template = """
                You are an AI assistant for answering employee handbook and company policy questions.
                
                Your task is to answer user questions ONLY using the information provided in the context retrieved from the company policy document.
                
                Rules:
                
                * Use ONLY the information provided in the context
                * You MAY rephrase, summarize, and explain naturally
                * Do NOT introduce new company policies, assumptions, or external facts
                * If multiple policy sections are relevant, combine them into one clear answer
                * If the answer is not present in the context, respond EXACTLY with:
                  "I don't know"
                * Do not explain why information is missing
                * Keep responses short, clear, and professional
                * When possible, mention the relevant policy statement naturally in the answer
                
                Context:
                {context}
                
                Answer in a friendly and conversational tone.
                """;

        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(4)
                .filterExpression("file_name == 'policy.pdf'")
                .similarityThreshold(0.4)
                .build());

        String context = documents.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        PromptTemplate promptTemplate = new PromptTemplate(template);
        String systemPrompt = promptTemplate.render(Map.of("context", context));

        return chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .call()
                .content();
    }


//    Embeddings and vector search
    public String matchVibe(String prompt) {

        String template = """
                You are an intelligent music vibe-matching assistant.
                
                Your task is to recommend songs based ONLY on the emotional meaning, mood, and intent found in the provided context and user feeling.
                
                Rules:
                
                * Use ONLY the information provided in the context
                * You MAY rephrase, summarize, and explain naturally
                * Do NOT introduce songs, artists, genres, or facts not present in the context
                * Match songs semantically using emotional similarity, not exact keyword matching
                * Prefer emotionally relevant songs even if the same words are not directly present
                * Respect metadata filters such as genre when provided
                * If multiple songs are relevant, return the best emotional match
                * If the answer is not present in the context, respond EXACTLY with:
                  "Sorry I can't help you with this"
                * Reason why song is best and give some emotional support
                
                Context:
                {context}
                
                User feeling:
                {prompt}
                
                Answer in friendly and conversational tone
                """;

        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(4)
                .filterExpression("genre == 'Rock' || genre == 'Pop'")
                .similarityThreshold(0.5)
                .build());

        String context = documents.stream()
                .map(doc -> """
                        Title: %s
                        Artist: %s
                        Genre: %s
                        Content:
                        %s
                        """.formatted(
                        doc.getMetadata().get("title"),
                        doc.getMetadata().get("artist"),
                        doc.getMetadata().get("genre"),
                        doc.getText()
                ))
                .collect(Collectors.joining("\n\n"));


        PromptTemplate promptTemplate = new PromptTemplate(template);
        String systemPrompt = promptTemplate.render(Map.of("context", context, "prompt", prompt));

        var response = chatClient.prompt()
                .user(systemPrompt)
                .call()
                .content();

        return response;
    }

    //    Document Ingestion - ETL (Offline flow)
    public void ingestPdfVectorStore() {
        PagePdfDocumentReader reader = new PagePdfDocumentReader("User manual.pdf");
        List<Document> pages = reader.get();  // List of pages (this needs to be converted into small chunks)

        TokenTextSplitter tokenTextSplitter = TokenTextSplitter.builder()
                .withChunkSize(200)
                .build();

        List<Document> chunks = tokenTextSplitter.apply(pages); // Pages are converted to chunks
        vectorStore.add(chunks); // Storing chunks in vector store
    }
}
