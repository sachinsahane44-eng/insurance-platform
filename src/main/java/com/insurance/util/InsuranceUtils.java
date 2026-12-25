package com.insurance.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public final class InsuranceUtils {
    private InsuranceUtils() {
    }

    public static String formatCurrency(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("amount cannot be null");
        }
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        return formatter.format(amount);
    }
}
