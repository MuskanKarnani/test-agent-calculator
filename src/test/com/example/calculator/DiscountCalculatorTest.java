package com.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountCalculatorTest {
    @Test
    void rejectsNegativeQuantity() {
        assertThrows(
            IllegalArgumentException.class,
            () -> DiscountCalculator.calculateDiscount(-1)
        );
    }

    @Test
    void givesNoDiscountBelowThreshold() {
        assertEquals(0.0, DiscountCalculator.calculateDiscount(9));
    }

    @Test
    void givesStandardDiscountAtAndAboveThreshold() {
        assertEquals(0.15, DiscountCalculator.calculateDiscount(10));
    }

    @Test
    void givesStandardDiscountAtHundred() {
        assertEquals(0.15, DiscountCalculator.calculateDiscount(100));
    }

    @Test
    void givesLargeOrderDiscountAboveHundred() {
        assertEquals(0.25, DiscountCalculator.calculateDiscount(101));
    }
}
