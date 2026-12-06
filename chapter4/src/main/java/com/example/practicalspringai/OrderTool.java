package com.example.practicalspringai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class OrderTool{

    @Tool(description = "Look up the status of a customer order by order ID")
    public OrderStatus getOrderStatus(
            @ToolParam(description = "The order ID, e.g. ORD-12345") String orderId) {
        // In a real application, query a database
        return new OrderStatus(orderId, "SHIPPED", LocalDate.now().plusDays(2));
    }
}

