package com.demo.pricing.service;

import com.demo.pricing.exception.ForbiddenOperationException;
import com.demo.pricing.model.CustomerType;
import com.demo.pricing.model.QuoteRequest;
import com.demo.pricing.model.QuoteResponse;
import com.demo.pricing.model.UserContext;
import com.demo.pricing.repository.PromoRepository;
import com.demo.pricing.security.AuthorizationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PricingServiceTest {

    private PricingService pricingService;

    @BeforeEach
    void setUp() {
        pricingService = new PricingService(new ApprovalPolicyService(), new AuthorizationService(), new PromoRepository());
    }

    @Test
    void shouldApplyPremiumDiscount() {
        QuoteRequest request = new QuoteRequest(CustomerType.PREMIUM, 100, 2, null, null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertEquals(200.0, response.subtotal());
        assertEquals(20.0, response.discount());
        assertEquals(180.0, response.finalPrice());
        assertFalse(response.approvalRequired());
    }

    @Test
    void shouldApplySave20Discount() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 100, 2, "SAVE20", null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertEquals(40.0, response.discount());
        assertEquals(160.0, response.finalPrice());
    }

    @Test
    void shouldNotCombinePremiumAndSave20() {
        QuoteRequest request = new QuoteRequest(CustomerType.PREMIUM, 300, 2, "SAVE20", null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertEquals(600.0, response.subtotal());
        assertEquals(120.0, response.discount());
        assertEquals(480.0, response.finalPrice());
        assertFalse(response.approvalRequired());
    }

    @Test
    void shouldRequireApprovalWhenFinalPriceExceedsThreshold() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 300, 2, null, null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertTrue(response.approvalRequired());
    }

    @Test
    void shouldAllowAdminToOverrideApproval() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 300, 2, null, false);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_ADMIN"));

        assertFalse(response.approvalRequired());
    }

    @Test
    void shouldRejectNonAdminApprovalOverride() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 300, 2, null, false);

        assertThrows(ForbiddenOperationException.class,
                () -> pricingService.calculateQuote(request, new UserContext("PRICING_USER")));
    }

    @Test
    void shouldReturnVipPriorityMessage() {
        QuoteRequest request = new QuoteRequest(CustomerType.VIP, 100, 2, "VIPFAST", null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertEquals(30.0, response.discount());
        assertEquals("VIP fast-track eligible", response.priorityMessage());
    }

    @Test
    void shouldReturnNullPriorityMessageForNonVipFast() {
        QuoteRequest request = new QuoteRequest(CustomerType.STANDARD, 100, 2, null, null);
        QuoteResponse response = pricingService.calculateQuote(request, new UserContext("PRICING_USER"));

        assertNull(response.priorityMessage());
    }
}
