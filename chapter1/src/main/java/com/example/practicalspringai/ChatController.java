package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
public class ChatController {
    private final ChatClient ollamaChatClient;
    private final ChatClient grokChatClient;

    public ChatController(
            @Qualifier("ollamaChatClient") ChatClient ollamaChatClient,
            @Qualifier("grokChatClient") ChatClient grokChatClient) {
        this.ollamaChatClient = ollamaChatClient;
        this.grokChatClient = grokChatClient;
    }


    @GetMapping("/chat/local")
    public String chatLocal(@RequestParam(defaultValue = "What is Quarkus?") String message) {
        return ollamaChatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/chat/grok")
    public String chatGrok(@RequestParam(defaultValue = "What is Quarkus?") String message) {
        return grokChatClient
                .prompt()
                .user(message)
                .call()
                .content();
    }

}
