package com.hnkharade.harshad.springAi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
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

    @Value("classpath:faq.pdf")
    Resource pdfFile;

    public String askAI(String prompt) {

        String template = """
                You are a AI assistant helping a developer.
                
                Rules:
                -Use ONLY the information provided in the context
                -You MAY rephrase, summarize, and explain in natural language
                -Do NOT introduce new concepts or facts
                -If multiple context sessions are relevant, combine them into a single explanation
                -If the answer is not present in the context,
                 respond EXACTLY with:
                 "I don't know"
                -Do not explain further
                -Do not paraphrase
                
                Context:
                {context}
                
                Answer in a friendly, conversational tone
                """;

        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(4)
                .filterExpression("file_name == 'faq.pdf'")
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
                .advisors(
                        new SimpleLoggerAdvisor()
                )
                .call()
                .content();
    }

//    Document Ingestion - ETL (Offline flow)
    public void ingestPdfVectorStore() {
        PagePdfDocumentReader reader = new PagePdfDocumentReader(pdfFile);
        List<Document> pages = reader.get();  // List of pages (this needs to be converted into small chunks)

        TokenTextSplitter tokenTextSplitter = TokenTextSplitter.builder()
                .withChunkSize(200)
                .build();

        List<Document> chunks = tokenTextSplitter.apply(pages); // Pages are converted to chunks
        vectorStore.add(chunks); // Storing chunks in vector store
    }
}
