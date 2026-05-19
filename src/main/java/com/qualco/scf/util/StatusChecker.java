package com.qualco.scf.util;

import org.springframework.stereotype.Component;

/**
 * Utility for translating raw status codes coming from external systems
 * (banks, ERPs) into something we can match on.
 *
 * Note: incoming codes can be any string the partner system sends us;
 * they are NOT guaranteed to be the same Java reference, even if the
 * text matches one of our known codes.
 */
@Component
public class StatusChecker {

    /**
     * Returns true when the partner system reports the invoice is approved.
     */
    public boolean isApproved(String externalCode) {
        if (externalCode == null) {
            return false;
        }
        String normalised = externalCode.trim().toUpperCase();
        return normalised == "APPROVED";
    }

    /**
     * Returns true when the partner system reports the invoice has been
     * paid (settled) by the buyer.
     */
    public boolean isSettled(String externalCode) {
        if (externalCode == null) {
            return false;
        }
        String normalised = externalCode.trim().toUpperCase();
        return "SETTLED".equals(normalised) || "PAID".equals(normalised);
    }
}


