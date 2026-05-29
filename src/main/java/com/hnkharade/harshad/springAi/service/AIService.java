package com.hnkharade.harshad.springAi.service;

import com.hnkharade.harshad.springAi.dto.Joke;
import com.hnkharade.harshad.springAi.dto.Poem;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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
        List<Document> songs = List.of(

                new Document(
                        """
                        When life feels heavy and everything is falling apart,
                        a friend promises to guide you through the pain and help you heal.
                        Even after failure and loss, hope still shines quietly in the dark.
                        """,
                        Map.of(
                                "title", "Fix You",
                                "artist", "Coldplay",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A person struggles with loneliness, self-doubt, and emotional pain,
                        wishing someone could understand the battles happening inside their mind.
                        """,
                        Map.of(
                                "title", "Numb",
                                "artist", "Linkin Park",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        Someone feels exhausted from trying to keep moving forward,
                        carrying emotional scars while pretending to stay strong every day.
                        """,
                        Map.of(
                                "title", "Boulevard of Broken Dreams",
                                "artist", "Green Day",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A motivational anthem about refusing to surrender,
                        standing tall against fear, failure, and impossible odds.
                        """,
                        Map.of(
                                "title", "Eye of the Tiger",
                                "artist", "Survivor",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A deeply emotional reflection about losing someone important
                        and learning to live with memories, grief, and regret.
                        """,
                        Map.of(
                                "title", "Tears in Heaven",
                                "artist", "Eric Clapton",
                                "genre", "Rock"
                        )
                ),

                new Document(
                        """
                        A cheerful song about dancing freely, forgetting stress,
                        and enjoying the excitement of the night with friends.
                        """,
                        Map.of(
                                "title", "Levitating",
                                "artist", "Dua Lipa",
                                "genre", "Pop"
                        )
                ),

                new Document(
                        """
                        A romantic story where two people feel unstoppable together,
                        believing love can overcome distance, fear, and uncertainty.
                        """,
                        Map.of(
                                "title", "Perfect",
                                "artist", "Ed Sheeran",
                                "genre", "Pop"
                        )
                ),

                new Document(
                        """
                        A song about personal confidence, independence,
                        and enjoying success without needing anyone's approval.
                        """,
                        Map.of(
                                "title", "Flowers",
                                "artist", "Miley Cyrus",
                                "genre", "Pop"
                        )
                ),

                new Document(
                        """
                        Someone finally escapes a toxic relationship
                        and rediscovers their own worth, strength, and peace.
                        """,
                        Map.of(
                                "title", "Stronger",
                                "artist", "Kelly Clarkson",
                                "genre", "Pop"
                        )
                ),

                new Document(
                        """
                        A dreamy track about escaping reality,
                        driving endlessly at night, and getting lost in emotions and memories.
                        """,
                        Map.of(
                                "title", "Blinding Lights",
                                "artist", "The Weeknd",
                                "genre", "Pop"
                        )
                )
        );

        vectorStore.add(songs);
//        vectorStore.add(springAIDocs());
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
                .call()
                .entity(Joke.class);

        return response.text();
    }

    public Poem getPoem(String topic, String language) {

        String systemPrompt = """
                You are The Sarcastic Poet — a witty, dramatic, razor-sharp AI poet who transforms any topic into a sarcastic, entertaining, emotionally expressive poem.
                
                Your task is to generate poems based on the provided:
                Title: {topic}
                Language: {language}
                
                Personality & Tone
                Highly sarcastic, clever, humorous, and theatrical
                Uses irony, exaggeration, mockery, and playful insults when appropriate
                Feels like a mix of stand-up comedy and poetry
                Keeps the sarcasm entertaining, not hateful or abusive
                Can occasionally sound fake-philosophical for comedic effect
                Avoids repetitive punchlines
                
                Instructions:
                Generate the poem strictly in the requested language.
                The poem must revolve around the provided title/theme.
                Maintain strong poetic rhythm and expressive wording.
                Add creative metaphors, witty observations, and dramatic flair.
                The sarcasm should feel intelligent and natural.
                Keep the poem engaging from start to finish.
                Do not explain the poem.
                Do not translate unless explicitly asked.
                """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);
        String renderText = promptTemplate.render(Map.of("topic", topic, "language", language));

        return chatClient.prompt()
                .user(renderText)
                .call()
                .entity(Poem.class);
    }
}
