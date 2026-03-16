package com.demo.pricing.controller;

import com.demo.pricing.model.CustomerType;
import com.demo.pricing.model.QuoteRequest;
import com.demo.pricing.model.QuoteResponse;
import com.demo.pricing.model.UserContext;
import com.demo.pricing.service.PricingService;
import com.demo.pricing.validation.QuoteValidator;
import org.springframework.web.bind.annotation.*;

//import com.demo.pricing.repository.PromoRepository;

@RestController
@RequestMapping("/orders")
public class QuoteController {

    private final PricingService pricingService;
    private final QuoteValidator quoteValidator;
   // private final PromoRepository promoRepository;

    public QuoteController(PricingService pricingService, QuoteValidator quoteValidator
                         //  ,PromoRepository promoRepository

    ) {
        this.pricingService = pricingService;
        this.quoteValidator = quoteValidator;
      //  this.promoRepository = promoRepository;
    }

    @PostMapping("/quote")
    public QuoteResponse quote(@RequestBody QuoteRequest request,
                               @RequestHeader("X-Internal-Role") String role) {
        quoteValidator.validate(request);

        String priorityMessage = null;
        if (request.customerType() == CustomerType.VIP
              //  && promoRepository.isValidPromo(request.promoCode())
                && "VIPFAST".equalsIgnoreCase(request.promoCode())) {
            priorityMessage = buildExpediteNote(request);
        }

        QuoteResponse response = pricingService.calculateQuote(request, new UserContext(role));

        return new QuoteResponse(
                response.subtotal(),
                response.discount(),
                response.finalPrice(),
                response.approvalRequired(),
                priorityMessage != null ? priorityMessage : response.priorityMessage()
        );
    }

    private String buildExpediteNote(QuoteRequest request) {
        return "VIP fast-track eligible";
    }
}