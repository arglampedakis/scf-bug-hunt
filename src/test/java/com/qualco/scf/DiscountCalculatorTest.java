package com.qualco.scf;

import com.qualco.scf.service.DiscountCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * A handful of sanity-check tests on the discount calculator.
 *
 * NOTE: these all pass on the current code. Don't be fooled — that doesn't
 * mean the code is correct. The tests just don't exercise every interesting
 * boundary.
 */
class DiscountCalculatorTest {

    private final DiscountCalculator calc = new DiscountCalculator();

    @Test
    void chargesFlatFeeWhenInvoiceIsAlreadyDueToday() {
        BigDecimal result = calc.calculateDiscount(new BigDecimal("100000"), 0);
        assertEquals(new BigDecimal("5.00"), result);
    }

    @Test
    void chargesProRataDiscountFor90DaysOut() {
        // Roughly 100000 * 0.03 * (90/365) ≈ 739.73
        BigDecimal result = calc.calculateDiscount(new BigDecimal("100000"), 90);
        assertTrue(result.compareTo(new BigDecimal("700")) > 0);
        assertTrue(result.compareTo(new BigDecimal("800")) < 0);
    }

    @Test
    void chargesProRataDiscountFor60DaysOut() {
        BigDecimal result = calc.calculateDiscount(new BigDecimal("50000"), 60);
        assertTrue(result.compareTo(BigDecimal.ZERO) > 0);
    }
}
