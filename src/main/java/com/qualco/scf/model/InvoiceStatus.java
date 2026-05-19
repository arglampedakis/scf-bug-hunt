package com.qualco.scf.model;

/**
 * Lifecycle of an invoice in the SCF platform.
 */
public enum InvoiceStatus {

    /** Issued by the supplier, awaiting buyer approval. */
    PENDING,

    /** Approved by the buyer, eligible to be financed. */
    APPROVED,

    /** Bought by the funder; supplier has been paid early. */
    FINANCED,

    /** Buyer has settled with the funder on the original due date. */
    SETTLED,

    /** Buyer rejected the invoice (mismatch, dispute, etc.). */
    REJECTED
}
