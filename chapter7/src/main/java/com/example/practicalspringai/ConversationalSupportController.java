package com.example.practicalspringai;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConversationalSupportController {

    private final ConversationalSupportService service;

    public ConversationalSupportController(ConversationalSupportService service) {
        this.service = service;
    }

    @PostMapping("/support/chat")
    public SupportResponse ask(@RequestBody String question,
                               @RequestHeader(defaultValue = "default") String conversationId) {
        return service.ask(question, conversationId);
    }
}