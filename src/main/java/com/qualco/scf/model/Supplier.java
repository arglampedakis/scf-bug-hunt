package com.qualco.scf.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Supplier {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String taxId;

    private String contactEmail;

    public Supplier() {}

    public Supplier(String name, String taxId, String contactEmail) {
        this.name = name;
        this.taxId = taxId;
        this.contactEmail = contactEmail;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTaxId() { return taxId; }
    public String getContactEmail() { return contactEmail; }

    public void setName(String name) { this.name = name; }
    public void setTaxId(String taxId) { this.taxId = taxId; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
}
