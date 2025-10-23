package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;

public final class StandardPolicies {
    private StandardPolicies(){}

    // 4% sobre bruto (salud + pensión simplificado)
    public static Money ssPens(Money base) {
        return base.percent(4.0);
    }

    // ARL configurable (por defecto usaremos 0.522% al crear las calculadoras)
    public static Money arl(Money base, double arlRatePct) {
        return base.percent(arlRatePct);
    }

    // Bono de alimentación fijo
    public static Money bonoAlimentacion() {
        return Money.of(1_000_000);
    }
}

