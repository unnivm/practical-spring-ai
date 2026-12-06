package com.example.spring_demo;

import com.example.practicalspringai.ConversationalSupportService;
import com.example.practicalspringai.SpringDemoApplication;
import com.example.practicalspringai.SupportResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.springframework.ai.ollama.OllamaChatModel;

@SpringBootTest(classes = SpringDemoApplication.class)
class ConversationalSupportServiceTests {

    @MockitoBean(name = "ollamaChatModel")
    private OllamaChatModel chatModel;

    @Autowired
    private ConversationalSupportService service;

    @Test
    void systemPromptContainsPolicyContextAndInstructions() {
        OllamaChatOptions options = OllamaChatOptions.builder().build();
        when(chatModel.getOptions()).thenReturn(options);

        ChatResponse mockResponse = new ChatResponse(
                List.of(new Generation(new AssistantMessage(
                        "{\"question\":\"test\",\"answer\":\"test\",\"orderId\":null}"))));
        given(chatModel.call(any(Prompt.class))).willReturn(mockResponse);

        service.ask("Can I return it?", "test-conversation");

        ArgumentCaptor<Prompt> captor = ArgumentCaptor.forClass(Prompt.class);
        verify(chatModel).call(captor.capture());
        String systemText = captor.getValue().getSystemMessage().getText();

        Assertions.assertEquals(systemText.contains("Provided Policy Documents"), true);
        Assertions.assertEquals(systemText.contains("Do not omit any part"), true);
        Assertions.assertEquals(systemText.contains("json"),true);

    }

    @Test
    void splitsMultiIntentQuestionOnAnd() {
        String[] parts = "What is the status of order ORD-12345 and what is the return policy?"
                .split("(?i)\\s+and\\s+");
        Assertions.assertEquals(parts.length,2);
        Assertions.assertEquals(parts[0].contains("ORD-12345"),true);
        Assertions.assertEquals(parts[1].contains("return policy"),true);
    }

    @Test
    void deserializesSupportResponse() {
        BeanOutputConverter<SupportResponse> converter = new BeanOutputConverter<>(SupportResponse.class);
        String json = """
    {"question":"Can I return it?","answer":"Yes","orderId":null}
    """;
        SupportResponse response = converter.convert(json);
        Assertions.assertEquals(response.answer().equals("Yes"),true);
        Assertions.assertEquals(response.orderId()==null,true);
    }

}