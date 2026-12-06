package com.example.practicalspringai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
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
public class ConversationalSupportService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final OrderTool orderTools;
    private final BeanOutputConverter<SupportResponse> converter;

    public ConversationalSupportService(@Qualifier("statelessChatClient") ChatClient chatClient,
                                        VectorStore vectorStore,
                                        OrderTool orderTools) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
        this.orderTools = orderTools;
        this.converter = new BeanOutputConverter<>(SupportResponse.class);
    }

    public SupportResponse ask(String question, String conversationId) {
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
                Do not omit any part of a multi-part question.
                If the conversation history already contains the information needed to answer, do not call a tool again.
                Only call the getOrderStatus tool if the user's question contains a specific order ID or clearly refers to an order discussed earlier in the conversation.
                If no order ID was retrieved, return null for the orderId field, not the string 'null'.
                Provided Policy Documents:
                %s

                %s
                """.formatted(policyContext, converter.getFormat());

        String raw = chatClient.prompt()
                .system(systemPrompt)
                .user(question)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, conversationId))
                .tools(orderTools)
                .call()
                .content();

        return converter.convert(raw);
    }
}
