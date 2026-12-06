package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.ToolCallingAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupportService {

    private final ChatClient statelessChatClient;
    private final VectorStore vectorStore;
    private final OrderTool orderTools;
    private final BeanOutputConverter<SupportResponse> converter;

    public SupportService(@Qualifier("statelessChatClient") ChatClient statelessChatClient,
                          VectorStore vectorStore,
                          OrderTool orderTools) {
        this.statelessChatClient = statelessChatClient;
        this.vectorStore = vectorStore;
        this.orderTools = orderTools;
        this.converter = new BeanOutputConverter<>(SupportResponse.class);
    }

    public SupportResponse ask(String question) {
        // split the question
        String[] parts = question.split("(?i)\\s+and\\s+");

        List<Document> allHits = new ArrayList<>();
        for (String part : parts) {
            String subQuery = part.trim();
            if (!subQuery.isEmpty()) {
                List<Document> hits = vectorStore.similaritySearch(
                        SearchRequest.builder()
                                .query(subQuery)
                                .topK(4)
                                .similarityThreshold(0.4)
                                .build()
                );
                allHits.addAll(hits);
            }
        }

        String policyContext = allHits.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        String systemPrompt = """
    You are a customer support assistant.
    Answer using the provided policy documents and any order information you retrieve.
    If the question asks about both an order and a policy, address both in your answer.
    If the question asks about the order id, address the actual status  not processing
    Do not omit any part of a multi-part question.
    
    Provided Policy Documents:
    %s
    
    %s
    """.formatted(policyContext, converter.getFormat());
        SupportResponse response = statelessChatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .tools(orderTools)
                .call()
                .entity(SupportResponse.class, spec -> spec.validateSchema());
        return response;
    }
}
