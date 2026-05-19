package com.qualco.scf.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Convenience wrapper for reading platform-wide configuration values.
 * Used from places that aren't Spring beans themselves (helper classes,
 * static utilities, etc.), so the lookup method is static.
 */
@Component
public class ConfigLoader {

    @Autowired
    private static Environment environment;

    @Value("${scf.bank-cutoff-hour:17}")
    private int bankCutoffHour;

    /**
     * Look up an arbitrary application property by key.
     */
    public static String getProperty(String key) {
        return environment.getProperty(key);
    }

    /**
     * Hour after which we stop sending payment instructions to the bank
     * for same-day execution.
     */
    public int getBankCutoffHour() {
        return bankCutoffHour;
    }
}

