package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class RagService {

    private final ChatClient statelessChatClient;
    private final VectorStore vectorStore;

    public RagService(@Qualifier("statelessChatClient") ChatClient statelessChatClient,
                      VectorStore vectorStore) {
        this.statelessChatClient = statelessChatClient;
        this.vectorStore = vectorStore;
    }

    public String ask(String question) {
        QuestionAnswerAdvisor advisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .topK(4)
                        .similarityThreshold(0.5)
                        .build())
                .build();

        return statelessChatClient.prompt()
                .user(question)
                .advisors(advisor)
                .call()
                .content();
    }
}