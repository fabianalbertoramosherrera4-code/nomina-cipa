package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;

public class AsalariadoCalculator implements PayrollCalculator {
    private final Money salarioMensual;
    private final int aniosEnEmpresa;
    private final double arlRatePct;

    public AsalariadoCalculator(Money salarioMensual, int aniosEnEmpresa, double arlRatePct) {
        this.salarioMensual = salarioMensual;
        this.aniosEnEmpresa = aniosEnEmpresa;
        this.arlRatePct = arlRatePct;
    }

    @Override public Money gross() {
        Money bonoAntig = (aniosEnEmpresa > 5) ? salarioMensual.percent(10.0) : Money.of(0);
        return salarioMensual.plus(bonoAntig);
    }

    @Override public Money benefits() {
        return StandardPolicies.bonoAlimentacion();
    }

    @Override public Money deductions() {
        Money g = gross();
        return StandardPolicies.ssPens(g).plus(StandardPolicies.arl(g, arlRatePct));
    }
}
