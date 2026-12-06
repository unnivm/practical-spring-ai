package com.example.practicalspringai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    @Bean
    public ChatClient ollamaChatClient(OllamaChatModel model) {
       
        return ChatClient.builder(model)
                .defaultSystem("You are a helpful Java assistant running locally.")
                .build();
    }

    @Bean
    public ChatClient grokChatClient(OpenAiChatModel model) {
              return ChatClient.builder(model)
                .defaultSystem("You are a helpful Java assistant powered by Grok.")
                .build();
    }

}
