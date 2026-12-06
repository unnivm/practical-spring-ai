package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ChatClient statelessChatClient;
    private final OrderTool orderTools;

    public OrderService(ChatClient statelessChatClient, OrderTool orderTools) {
        this.statelessChatClient = statelessChatClient;
        this.orderTools = orderTools;
    }
    public String askAboutOrder(String question) {
        return statelessChatClient.prompt()
                .user(question)
                .tools(orderTools)
                .call()
                .content();
    }
}
