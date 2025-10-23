package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;

public interface PayrollCalculator {
    Money gross();       // Salario bruto
    Money benefits();    // Beneficios pagados en nómina
    Money deductions();  // Deducciones
    default Money net() {
        Money net = gross().plus(benefits()).minus(deductions());
        if (net.asBigDecimal().signum() < 0) {
            throw new IllegalStateException("El salario neto no puede ser negativo");
        }
        return net;
    }
}
