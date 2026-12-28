package com.example.calculator;

public final class DiscountCalculator {
    private DiscountCalculator() {
    }

    public static double calculateDiscount(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must not be negative");
        }
        if (quantity > 500) {
            return 0.30;
        }
        if (quantity >= 10 && quantity <= 100) {
            return 0.15;
        }
        if (quantity > 100) {
            return 0.25;
        }
        return 0.0;
    }
}
