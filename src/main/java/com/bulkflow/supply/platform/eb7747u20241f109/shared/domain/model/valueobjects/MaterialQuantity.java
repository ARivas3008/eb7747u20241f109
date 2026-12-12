package com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;


public record MaterialQuantity(BigDecimal amount, com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialUnit unit) {
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public MaterialQuantity {
        if (amount == null || unit == null || amount.signum() < 0 || amount.compareTo(MAX_AMOUNT) > 0)
            throw new IllegalArgumentException("quantity.invalid");
        try {
            amount = amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException("quantity.invalid", exception);
        }
    }

    public MaterialQuantity subtract(MaterialQuantity requested) {
        if (requested == null || unit != requested.unit())
            throw new IllegalArgumentException("quantity.unitMismatch");
        if (amount.compareTo(requested.amount()) < 0)
            throw new IllegalArgumentException("quantity.insufficient");
        return new MaterialQuantity(amount.subtract(requested.amount()), unit);
    }
}