package com.example.practicalspringai;

import java.time.LocalDate;

public record OrderStatus(String orderId,
                          String status,
                          LocalDate estimatedDelivery) {}