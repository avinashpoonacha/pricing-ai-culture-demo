package com.demo.pricing.model;

public record UserContext(String role) {

    public boolean isAdmin() {
        return "PRICING_ADMIN".equalsIgnoreCase(role);
    }
}
