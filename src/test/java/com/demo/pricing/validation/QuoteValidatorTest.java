package com.demo.pricing.validation;

import com.demo.pricing.exception.InvalidQuoteRequestException;
import com.demo.pricing.model.CustomerType;
import com.demo.pricing.model.QuoteRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class QuoteValidatorTest {

    private final QuoteValidator quoteValidator = new QuoteValidator();

    @Test
    void shouldRejectInvalidQuantity() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 100, 0, null, null);

        assertThrows(InvalidQuoteRequestException.class, () -> quoteValidator.validate(request));
    }

    @Test
    void shouldRejectInvalidItemPrice() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 0, 1, null, null);

        assertThrows(InvalidQuoteRequestException.class, () -> quoteValidator.validate(request));
    }

    @Test
    void shouldRejectLongPromoCode() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 100, 1, "123456789012345678901", null);

        assertThrows(InvalidQuoteRequestException.class, () -> quoteValidator.validate(request));
    }

    @Test
    void shouldAcceptValidRequest() {
        QuoteRequest request = new QuoteRequest(CustomerType.PREMIUM, 100, 1, "SAVE20", null);

        assertDoesNotThrow(() -> quoteValidator.validate(request));
    }
}
