package com.example.practicalspringai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class OrderTool{

    @Tool(description = "Look up the status of a specific customer order. "
            + "Call this tool only when the user explicitly provides an order ID.")
    public OrderStatus getOrderStatus(
            @ToolParam(description = "The order ID provided by the user") String orderId) {
        return new OrderStatus(orderId, "SHIPPED", LocalDate.now().plusDays(2));
    }
}

