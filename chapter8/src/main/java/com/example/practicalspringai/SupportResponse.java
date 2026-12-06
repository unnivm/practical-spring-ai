package com.example.practicalspringai;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record SupportResponse(
        @JsonPropertyDescription("The customer's question, restated briefly")
        String question,

        @JsonPropertyDescription("The answer to the customer's question")
        String answer,

        @JsonPropertyDescription("The order ID that was looked up, or null if no lookup occurred")
        String orderId

) { }
