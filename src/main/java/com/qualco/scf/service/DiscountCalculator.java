package com.qualco.scf.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Calculates the early-payment discount.
 *
 * Business rule:
 *   - If 30 or more days remain until the invoice's original due date,
 *     we charge the full annualised rate (3%).
 *   - Otherwise we apply a small flat fee instead.
 */
@Service
public class DiscountCalculator {

    private static final BigDecimal ANNUAL_RATE = new BigDecimal("0.03");
    private static final BigDecimal DAYS_IN_YEAR = new BigDecimal("365");
    private static final BigDecimal FLAT_FEE = new BigDecimal("5.00");

    /**
     * @param invoiceAmount face value of the invoice in EUR
     * @param daysUntilDue  number of days from today to the original due date
     * @return discount amount the supplier accepts to be paid early
     */
    public BigDecimal calculateDiscount(BigDecimal invoiceAmount, int daysUntilDue) {
        if (daysUntilDue > 30) {
            // pro-rata over 365 days
            BigDecimal daysFraction = new BigDecimal(daysUntilDue)
                    .divide(DAYS_IN_YEAR, 6, RoundingMode.HALF_UP);
            return invoiceAmount.multiply(ANNUAL_RATE)
                    .multiply(daysFraction)
                    .setScale(2, RoundingMode.HALF_UP);
        }
        return FLAT_FEE;
    }
}

