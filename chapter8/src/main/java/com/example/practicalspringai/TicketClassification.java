package com.example.practicalspringai;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record TicketClassification(
        @JsonPropertyDescription("One of: BILLING, TECHNICAL, ACCOUNT, OTHER")
        String category,

        @JsonPropertyDescription("One of: LOW, MEDIUM, HIGH")
        String priority,

        @JsonPropertyDescription("A one-sentence summary of the ticket")
        String summary

) { }
