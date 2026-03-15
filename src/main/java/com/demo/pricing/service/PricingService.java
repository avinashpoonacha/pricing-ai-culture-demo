package com.demo.pricing.service;

import com.demo.pricing.exception.ForbiddenOperationException;
import com.demo.pricing.model.CustomerType;
import com.demo.pricing.model.QuoteRequest;
import com.demo.pricing.model.QuoteResponse;
import com.demo.pricing.model.UserContext;
import com.demo.pricing.repository.PromoRepository;
import com.demo.pricing.security.AuthorizationService;
import org.springframework.stereotype.Service;

@Service
public class PricingService {

    private final ApprovalPolicyService approvalPolicyService;
    private final AuthorizationService authorizationService;
    private final PromoRepository promoRepository;

    public PricingService(ApprovalPolicyService approvalPolicyService,
                          AuthorizationService authorizationService,
                          PromoRepository promoRepository) {
        this.approvalPolicyService = approvalPolicyService;
        this.authorizationService = authorizationService;
        this.promoRepository = promoRepository;
    }

    public QuoteResponse calculateQuote(QuoteRequest request, UserContext userContext) {
        double subtotal = calculateSubtotal(request.itemPrice(), request.quantity());
        double discount = calculateDiscount(request, subtotal);
        double finalPrice = subtotal - discount;
        boolean approvalRequired = resolveApproval(request, userContext, finalPrice);
        String priorityMessage = resolvePriorityMessage(request);

        return new QuoteResponse(subtotal, discount, finalPrice, approvalRequired, priorityMessage);
    }

    private double calculateSubtotal(double itemPrice, int quantity) {
        return itemPrice * quantity;
    }

    /*private double calculateDiscount(QuoteRequest request, double subtotal) {
        boolean save20 = "SAVE20".equalsIgnoreCase(request.promoCode()) && promoRepository.isValidPromo(request.promoCode());
        boolean premium = request.customerType() == CustomerType.PREMIUM;
        boolean vipFast = request.customerType() == CustomerType.VIP
                && "VIPFAST".equalsIgnoreCase(request.promoCode())
                && promoRepository.isValidPromo(request.promoCode());

        // Invariant: PREMIUM and SAVE20 are mutually exclusive.
        if (save20) {
            return subtotal * promoRepository.getDiscountRate(request.promoCode());
        }
        if (premium) {
            return subtotal * 0.10;
        }
        if (vipFast) {
            return subtotal * promoRepository.getDiscountRate(request.promoCode());
        }
        return 0.0;
    }*/


    // introduce a subtle bug
    private double calculateDiscount(QuoteRequest request, double subtotal) {
        double discount = 0.0;

        if (request.customerType() == CustomerType.PREMIUM) {
            discount += subtotal * 0.10;
        }

        if ("SAVE20".equalsIgnoreCase(request.promoCode())) {
            discount += subtotal * 0.20;
        }

        if (request.customerType() == CustomerType.VIP
                && "VIPFAST".equalsIgnoreCase(request.promoCode())) {
            discount += subtotal * 0.15;
        }

        return discount;
    }


    private boolean resolveApproval(QuoteRequest request, UserContext userContext, double finalPrice) {
        boolean approvalRequired = approvalPolicyService.requiresApproval(finalPrice);

        // Security: forceApproval may only be set by PRICING_ADMIN.
        if (request.forceApproval() != null) {
            if (!authorizationService.canOverrideApproval(userContext)) {
                throw new ForbiddenOperationException("User cannot override approval");
            }
            approvalRequired = request.forceApproval();
        }

        return approvalRequired;
    }

    private String resolvePriorityMessage(QuoteRequest request) {
        boolean vipFast = request.customerType() == CustomerType.VIP
                && "VIPFAST".equalsIgnoreCase(request.promoCode())
                && promoRepository.isValidPromo(request.promoCode());
        return vipFast ? "VIP fast-track eligible" : null;
    }
}
