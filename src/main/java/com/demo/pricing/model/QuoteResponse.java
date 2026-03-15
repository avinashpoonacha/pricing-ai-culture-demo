package com.demo.pricing.model;

public record QuoteResponse(
        double subtotal,
        double discount,
        double finalPrice,
        boolean approvalRequired,
        String priorityMessage
) {
}
