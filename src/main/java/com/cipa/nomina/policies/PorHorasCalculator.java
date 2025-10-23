package com.cipa.nomina.policies;

import com.cipa.nomina.exceptions.BusinessException;
import com.cipa.nomina.util.Money;

public class PorHorasCalculator implements PayrollCalculator {
    private final double horasTrabajadas;
    private final Money tarifaHora;
    private final int aniosEnEmpresa;
    private final boolean aceptaFondoAhorro;
    private final double arlRatePct;

    public PorHorasCalculator(double horasTrabajadas, Money tarifaHora, int aniosEnEmpresa, boolean aceptaFondoAhorro, double arlRatePct) {
        if (horasTrabajadas < 0) throw new BusinessException("Las horas no pueden ser negativas");
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
        this.aniosEnEmpresa = aniosEnEmpresa;
        this.aceptaFondoAhorro = aceptaFondoAhorro;
        this.arlRatePct = arlRatePct;
    }

    @Override public Money gross() {
        double normales = Math.min(40d, horasTrabajadas);
        double extras = Math.max(0d, horasTrabajadas - 40d);
        Money pagoNormales = tarifaHora.times(normales);
        Money pagoExtras = tarifaHora.times(1.5).times(extras);
        return pagoNormales.plus(pagoExtras);
    }

    @Override public Money benefits() {
        return Money.of(0);
    }

    @Override public Money deductions() {
        Money g = gross();
        return StandardPolicies.ssPens(g).plus(StandardPolicies.arl(g, arlRatePct));
    }

    /** Aporte que hace la empresa (2%) si >1 año y acepta. No suma al neto del empleado. */
    public Money employerSavingsFund() {
        if (aniosEnEmpresa > 1 && aceptaFondoAhorro) return gross().percent(2.0);
        return Money.of(0);
    }
}
