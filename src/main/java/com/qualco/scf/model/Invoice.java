package com.qualco.scf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * An invoice raised by a supplier against a buyer.
 */
@Entity
public class Invoice {

    @Id
    @GeneratedValue
    private Long id;

    private String invoiceNumber;

    private BigDecimal amount;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    public Invoice() {}

    public Invoice(String invoiceNumber, BigDecimal amount, LocalDate dueDate,
                   InvoiceStatus status, Supplier supplier) {
        this.invoiceNumber = invoiceNumber;
        this.amount = amount;
        this.dueDate = dueDate;
        this.status = status;
        this.supplier = supplier;
    }

    public Long getId() { return id; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public InvoiceStatus getStatus() { return status; }
    public Supplier getSupplier() { return supplier; }

    public void setStatus(InvoiceStatus status) { this.status = status; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
