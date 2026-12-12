package com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;

public record WaterVolume(BigDecimal amount, String unit) {

    private static final Set<String> ALLOWED_UNITS = Set.of("M3", "L");
    private static final int MAX_INTEGER_DIGITS = 13;
    private static final int MAX_SCALE = 2;

    public WaterVolume {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Water volume amount must be non-negative.");
        }
        BigDecimal normalized = amount.stripTrailingZeros();
        if (normalized.scale() > MAX_SCALE) {
            throw new IllegalArgumentException("Water volume amount cannot have more than 2 decimal places.");
        }
        int integerDigits = normalized.precision() - normalized.scale();
        if (integerDigits > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Water volume amount exceeds DECIMAL(15,2) precision.");
        }
        if (unit == null || !ALLOWED_UNITS.contains(unit)) {
            throw new IllegalArgumentException("Water volume unit must be M3 or L.");
        }
    }

    public WaterVolume subtract(WaterVolume other) {
        if (other == null) {
            throw new IllegalArgumentException("Volume to subtract cannot be null.");
        }
        if (!this.unit.equals(other.unit)) {
            throw new IllegalArgumentException("Cannot subtract volumes with different units.");
        }
        BigDecimal remaining = this.amount.subtract(other.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resulting water volume cannot be negative.");
        }
        return new WaterVolume(remaining, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WaterVolume that)) return false;
        return this.amount.compareTo(that.amount) == 0 && Objects.equals(this.unit, that.unit);
    }

    @Override
    public int hashCode() {
        BigDecimal canonicalAmount = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        return Objects.hash(canonicalAmount, unit);
    }
}