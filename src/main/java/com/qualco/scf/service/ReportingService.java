package com.qualco.scf.service;

import com.qualco.scf.model.Invoice;
import com.qualco.scf.model.InvoiceStatus;
import com.qualco.scf.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Computes the numbers shown on the bank's SCF dashboard.
 *
 * Most banks check this dashboard every morning and care a lot about
 * the financing rate &mdash; how much of the approved invoice volume is
 * actually being financed.
 */
@Service
public class ReportingService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    /**
     * What fraction of approved invoices have been financed?
     * <p>
     * Returns a value between 0.0 (none financed) and 1.0 (every approved
     * invoice has been financed). The dashboard multiplies this by 100
     * and shows it as a percentage.
     */
    public double getFinancingRate() {
        List<Invoice> approved = invoiceRepository.findByStatus(InvoiceStatus.APPROVED);
        List<Invoice> financed = invoiceRepository.findByStatus(InvoiceStatus.FINANCED);

        int eligibleCount = approved.size() + financed.size();
        if (eligibleCount == 0) {
            return 0.0;
        }

        int financedCount = financed.size();
        return financedCount / eligibleCount;
    }
}

