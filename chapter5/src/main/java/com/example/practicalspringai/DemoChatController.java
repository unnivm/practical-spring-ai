package com.example.practicalspringai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoChatController {

    private ChatClient statelessChatClient;
    public  DemoChatController(ChatClient statelessChatClient) {
        this.statelessChatClient = statelessChatClient;
    }

    @GetMapping("/mychat")
    public String myChat(@RequestParam String message) {
            return statelessChatClient
                    .prompt()
                    .user(message)
                    .call()
                    .content();
    }
}
