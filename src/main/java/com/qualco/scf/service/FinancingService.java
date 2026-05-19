package com.qualco.scf.service;

import com.qualco.scf.model.Invoice;
import com.qualco.scf.model.InvoiceStatus;
import com.qualco.scf.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Quotes and executes the early-payment financing transaction.
 *
 * Quote formula:
 *   netToSupplier = invoiceAmount - discount - platformFee
 *
 * Where:
 *   - discount      = annualised rate * invoiceAmount * (daysUntilDue / 365)
 *   - platformFee   = a small flat fee QUALCO charges per financed invoice
 *
 * The quoted amount is what we wire to the supplier's bank account.
 */
@Service
public class FinancingService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private DiscountCalculator discountCalculator;

    @Value("${scf.platform-fee:2.50}")
    private BigDecimal platformFee;

    /**
     * Calculate what the supplier will actually receive if they request
     * early payment today.
     */
    public BigDecimal quoteNetAmount(Invoice invoice) {
        long days = ChronoUnit.DAYS.between(LocalDate.now(), invoice.getDueDate());

        BigDecimal discount = discountCalculator.calculateDiscount(
                invoice.getAmount(), (int) days);

        BigDecimal net = invoice.getAmount();
        net.subtract(discount);
        net = net.subtract(platformFee);

        return net.setScale(2, RoundingMode.HALF_UP);
    }

    @Transactional
    public BigDecimal financeInvoice(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found"));

        if (invoice.getStatus() != InvoiceStatus.APPROVED) {
            throw new IllegalStateException(
                    "Only APPROVED invoices can be financed; this one is " + invoice.getStatus());
        }

        BigDecimal netToSupplier = quoteNetAmount(invoice);

        invoice.setStatus(InvoiceStatus.FINANCED);
        invoiceRepository.save(invoice);

        return netToSupplier;
    }
}


