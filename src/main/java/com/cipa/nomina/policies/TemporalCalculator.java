package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;

public class TemporalCalculator implements PayrollCalculator {
    private final Money salarioMensual;
    private final double arlRatePct;

    public TemporalCalculator(Money salarioMensual, double arlRatePct) {
        this.salarioMensual = salarioMensual;
        this.arlRatePct = arlRatePct;
    }

    @Override public Money gross() { return salarioMensual; }

    @Override public Money benefits() { return Money.of(0); }

    @Override public Money deductions() {
        Money g = gross();
        return StandardPolicies.ssPens(g).plus(StandardPolicies.arl(g, arlRatePct));
    }
}
