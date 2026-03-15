package com.demo.pricing.repository;

import org.springframework.stereotype.Repository;

import java.util.Locale;

@Repository
public class PromoRepository {

    public boolean isValidPromo(String promoCode) {
        if (promoCode == null || promoCode.isBlank()) {
            return false;
        }
        return switch (promoCode.toUpperCase(Locale.ROOT)) {
            case "SAVE20", "VIPFAST" -> true;
            default -> false;
        };
    }

    public double getDiscountRate(String promoCode) {
        if (promoCode == null || promoCode.isBlank()) {
            return 0.0;
        }
        return switch (promoCode.toUpperCase(Locale.ROOT)) {
            case "SAVE20" -> 0.20;
            case "VIPFAST" -> 0.15;
            default -> 0.0;
        };
    }
}
