package com.demo.pricing.service;

import com.demo.pricing.model.CustomerType;
import com.demo.pricing.model.QuoteRequest;
import com.demo.pricing.model.QuoteResponse;
import com.demo.pricing.model.UserContext;
import com.demo.pricing.repository.PromoRepository;
import com.demo.pricing.security.AuthorizationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    private PricingService pricingService;

    @BeforeEach
    void setUp() {
        ApprovalPolicyService approvalPolicyService = new ApprovalPolicyService();
        AuthorizationService authorizationService = new AuthorizationService();
        PromoRepository promoRepository = new PromoRepository();

        pricingService = new PricingService(
                approvalPolicyService,
                authorizationService,
                promoRepository
        );
    }

    @Test
    void shouldReturnQuoteForPremiumCustomer() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.PREMIUM,
                100.0,
                2,
                null,
                null
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_USER")
        );

        assertNotNull(response);
        assertEquals(200.0, response.subtotal());
        assertTrue(response.discount() > 0);
        assertTrue(response.finalPrice() < response.subtotal());
    }

    @Test
    void shouldApplyPromoCodeWhenPresent() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.STANDARD,
                100.0,
                2,
                "SAVE20",
                null
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_USER")
        );

        assertNotNull(response);
        assertEquals(200.0, response.subtotal());
        assertTrue(response.discount() > 0);
        assertTrue(response.finalPrice() < response.subtotal());
    }

    @Test
    void shouldSetApprovalForLargeOrders() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.STANDARD,
                300.0,
                2,
                null,
                null
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_USER")
        );

        assertNotNull(response);
        assertTrue(response.approvalRequired());
    }

    @Test
    void shouldReturnVipPriorityMessageWhenApplicable() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.VIP,
                100.0,
                2,
                "VIPFAST",
                null
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_USER")
        );

        assertNotNull(response);
        assertEquals("VIP fast-track eligible", response.priorityMessage());
        assertTrue(response.discount() > 0);
    }

    @Test
    void shouldAllowAdminToOverrideApproval() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.STANDARD,
                400.0,
                2,
                null,
                false
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_ADMIN")
        );

        assertNotNull(response);
        assertFalse(response.approvalRequired());
    }

    @Test
    void shouldCalculateQuoteSuccessfully() {
        QuoteRequest request = new QuoteRequest(
                CustomerType.PREMIUM,
                150.0,
                2,
                "SAVE20",
                null
        );

        QuoteResponse response = pricingService.calculateQuote(
                request,
                new UserContext("PRICING_USER")
        );

        assertNotNull(response);
        assertTrue(response.subtotal() > 0);
        assertTrue(response.finalPrice() > 0);
    }
}