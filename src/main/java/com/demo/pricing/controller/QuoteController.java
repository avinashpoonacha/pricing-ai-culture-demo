package com.demo.pricing.controller;

import com.demo.pricing.model.QuoteRequest;
import com.demo.pricing.model.QuoteResponse;
import com.demo.pricing.model.UserContext;
import com.demo.pricing.service.PricingService;
import com.demo.pricing.validation.QuoteValidator;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class QuoteController {

    private final QuoteValidator quoteValidator;
    private final PricingService pricingService;

    public QuoteController(QuoteValidator quoteValidator, PricingService pricingService) {
        this.quoteValidator = quoteValidator;
        this.pricingService = pricingService;
    }

    @PostMapping("/quote")
    public QuoteResponse quote(@RequestBody QuoteRequest request,
                               @RequestHeader("X-Internal-Role") String role) {
        quoteValidator.validate(request);
        return pricingService.calculateQuote(request, new UserContext(role));
    }
}
