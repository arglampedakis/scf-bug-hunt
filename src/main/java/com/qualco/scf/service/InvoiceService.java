package com.qualco.scf.service;

import com.qualco.scf.model.Invoice;
import com.qualco.scf.model.InvoiceStatus;
import com.qualco.scf.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Operations on invoices: finding them, transitioning them between statuses,
 * and housekeeping like clearing out invoices that have aged out.
 */
@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    /**
     * Returns every invoice currently in APPROVED status &mdash;
     * the ones a funder is allowed to finance.
     */
    public List<Invoice> findApproved() {
        return invoiceRepository.findByStatus(InvoiceStatus.PENDING);
    }

    /**
     * Approve a pending invoice on behalf of the buyer.
     */
    public void approve(Long invoiceId) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found: " + invoiceId));

        if (invoice.getStatus() != InvoiceStatus.PENDING) {
            throw new IllegalStateException("Only PENDING invoices can be approved");
        }

        invoice.setStatus(InvoiceStatus.APPROVED);
        invoiceRepository.save(invoice);
    }

    /**
     * Sweep: drop any invoice that's already past its due date and was never
     * settled. Returns how many were removed from the input list.
     *
     * The caller passes a list it owns; we mutate it in place.
     */
    public int expireOldInvoices(List<Invoice> invoices) {
        LocalDate today = LocalDate.now();
        int removed = 0;
        for (Invoice invoice : invoices) {
            boolean isPast = invoice.getDueDate().isBefore(today);
            boolean notSettled = invoice.getStatus() != InvoiceStatus.SETTLED;
            if (isPast && notSettled) {
                invoices.remove(invoice);
                removed++;
            }
        }
        return removed;
    }
}

