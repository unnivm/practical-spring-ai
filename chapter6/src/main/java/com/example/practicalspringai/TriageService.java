package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

@Service
public class TriageService {

    private final ChatClient statelessChatClient;
    private final BeanOutputConverter<TicketClassification> converter;

    public TriageService(ChatClient statelessChatClient) {
        this.statelessChatClient = statelessChatClient;
        this.converter = new BeanOutputConverter<>(TicketClassification.class);
    }

    public TicketClassification classify(String ticketText) {
        String response = statelessChatClient.prompt()
                .system("You classify support tickets. " + converter.getFormat())
                .user(ticketText)
                .call()
                .content();

        return converter.convert(response);
    }

}
