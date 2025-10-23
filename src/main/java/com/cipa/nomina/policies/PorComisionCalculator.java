package com.cipa.nomina.policies;

import com.cipa.nomina.exceptions.BusinessException;
import com.cipa.nomina.util.Money;

public class PorComisionCalculator implements PayrollCalculator {
    private final Money salarioBase;
    private final Money ventas;
    private final double porcentajeComision; // ej. 5 => 5%
    private final double arlRatePct;

    public PorComisionCalculator(Money salarioBase, Money ventas, double porcentajeComision, double arlRatePct) {
        if (ventas.asBigDecimal().signum() < 0) {
            throw new BusinessException("Las ventas no pueden ser negativas");
        }
        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.porcentajeComision = porcentajeComision;
        this.arlRatePct = arlRatePct;
    }

    @Override
    public Money gross() {
        Money comision = ventas.percent(porcentajeComision);
        Money bonoVentasAltas = (ventas.asBigDecimal()
                .compareTo(Money.of(20_000_000).asBigDecimal()) > 0)
                ? ventas.percent(3.0)
                : Money.of(0);
        return salarioBase.plus(comision).plus(bonoVentasAltas);
    }

    @Override
    public Money benefits() {
        // Bono de alimentación fijo
        return StandardPolicies.bonoAlimentacion();
    }

    @Override
    public Money deductions() {
        Money g = gross();
        return StandardPolicies.ssPens(g).plus(StandardPolicies.arl(g, arlRatePct));
    }
}
