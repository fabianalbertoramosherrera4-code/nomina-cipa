package com.cipa.nomina.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Value Object para manejar dinero con precisión decimal. */
public final class Money {
    private final BigDecimal amount;

    public static Money of(long value) { return new Money(BigDecimal.valueOf(value)); }
    public static Money of(double value) { return new Money(BigDecimal.valueOf(value)); }
    public static Money of(BigDecimal value) { return new Money(value); }

    private Money(BigDecimal value) {
        this.amount = value.setScale(2, RoundingMode.HALF_UP);
    }

    public Money plus(Money other) { return new Money(this.amount.add(other.amount)); }
    public Money minus(Money other) { return new Money(this.amount.subtract(other.amount)); }
    public Money times(double factor) { return new Money(this.amount.multiply(BigDecimal.valueOf(factor))); }
    public Money percent(double pct) { return times(pct / 100.0); }

    public BigDecimal asBigDecimal() { return amount; }
    public double toDouble() { return amount.doubleValue(); }

    @Override public String toString() { return "$" + amount; }
    @Override public boolean equals(Object o) { return (o instanceof Money m) && amount.equals(m.amount); }
    @Override public int hashCode() { return Objects.hash(amount); }
}
