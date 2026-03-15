package com.demo.pricing.model;

public record QuoteRequest(
        CustomerType customerType,
        double itemPrice,
        int quantity,
        String promoCode,
        Boolean forceApproval
) {
}
