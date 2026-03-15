package com.demo.pricing.validation;

import com.demo.pricing.exception.InvalidQuoteRequestException;
import com.demo.pricing.model.QuoteRequest;
import org.springframework.stereotype.Component;

@Component
public class QuoteValidator {

    public void validate(QuoteRequest request) {
        if (request == null) {
            throw new InvalidQuoteRequestException("Quote request is required");
        }
        if (request.customerType() == null) {
            throw new InvalidQuoteRequestException("Customer type is required");
        }
        if (request.itemPrice() <= 0) {
            throw new InvalidQuoteRequestException("Item price must be greater than zero");
        }
        if (request.quantity() <= 0) {
            throw new InvalidQuoteRequestException("Quantity must be greater than zero");
        }
        if (request.promoCode() != null && request.promoCode().length() > 20) {
            throw new InvalidQuoteRequestException("Promo code must be 20 characters or less");
        }
    }
}
