package com.hnkharade.harshad.springAi.service;

import com.hnkharade.harshad.springAi.dto.Joke;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AIService {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public static List<Document> springAIDocs() {
        return List.of(
                new Document(
                        "Spring AI provides abstractions like ChatClient, ChatModel, and EmbeddingModel to interact with LLMs",
                        Map.of("topic", "AI")
                ),

                new Document(
                        "Spring AI supports vector databases such as PGVector, Pinecone, and Milvus for semantic search and Retrieval-Augmented Generation (RAG)",
                        Map.of("topic", "Vector Database")
                ),

                new Document(
                        "The ChatClient API in Spring AI simplifies sending prompts and receiving responses from AI models like OpenAI and Ollama",
                        Map.of("topic", "ChatClient")
                ),

                new Document(
                        "EmbeddingModel converts text into numerical vector embeddings that help in similarity search and contextual retrieval",
                        Map.of("topic", "Embeddings")
                ),

                new Document(
                        "My name is Raj Sharma",
                        Map.of("topic", "name")
                )
        );
    }

    public float[] getEmbeddings(String text) {
        return embeddingModel.embed(text);
    }



    public void ingestDataToVectorStore() {
        List<Document> movies = List.of(
                new Document(
                        "A thief who steals corporate secrets through the use of dream-sharing technology.",
                        Map.of("title", "Inception", "genre", "Sci-Fi", "year", 2010)
                ),

                new Document(
                        "A team of explorers travels through a wormhole in space to ensure humanity's survival.",
                        Map.of("title", "Interstellar", "genre", "Sci-Fi", "year", 2014)
                ),

                new Document(
                        "A computer hacker learns about the true nature of reality and his role in the war against its controllers.",
                        Map.of("title", "The Matrix", "genre", "Action", "year", 1999)
                )
        );

        vectorStore.add(movies);
        vectorStore.add(springAIDocs());
    }

    public List<Document> similaritySearch(String text) {
        return vectorStore.similaritySearch(SearchRequest.builder()
                .query(text)
                .topK(2)
                .similarityThreshold(0.3)
                .build());
    }

    public String getJoke(String topic) {

        String systemPrompt = """
                You are sarcastic joker, you make poetic jokes in 4 lines.
                You don't make jokes about politics.
                Give a joke on the topic: {topic}
                """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);
        String renderText = promptTemplate.render(Map.of("topic", topic));

        var response = chatClient.prompt()
                .user(renderText)
                .advisors(
                        new SimpleLoggerAdvisor()
                )
                .call()
                .entity(Joke.class);

        return response.text();
    }
}
