package com.qualco.scf.controller;

import com.qualco.scf.service.FinancingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/financing")
public class FinancingController {

    @Autowired
    private FinancingService financingService;

    @PostMapping("/{invoiceId}/finance")
    public Map<String, BigDecimal> finance(@PathVariable Long invoiceId) {
        BigDecimal net = financingService.financeInvoice(invoiceId);
        return Map.of("netToSupplier", net);
    }
}
