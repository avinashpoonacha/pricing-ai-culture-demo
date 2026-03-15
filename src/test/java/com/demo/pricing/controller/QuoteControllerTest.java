package com.demo.pricing.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class QuoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnQuoteForValidRequest() throws Exception {
        mockMvc.perform(post("/orders/quote")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Internal-Role", "PRICING_USER")
                        .content("""
                                {
                                  \"customerType\": \"PREMIUM\",
                                  \"itemPrice\": 100,
                                  \"quantity\": 2,
                                  \"promoCode\": null,
                                  \"forceApproval\": null
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subtotal").value(200.0))
                .andExpect(jsonPath("$.discount").value(20.0))
                .andExpect(jsonPath("$.approvalRequired").value(false));
    }
}
