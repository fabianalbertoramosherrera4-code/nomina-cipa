package com.cipa.nomina.services;

import com.cipa.nomina.policies.PayrollCalculator;
import com.cipa.nomina.util.Money;

public class PayrollService {
    public Payslip generar(String nombreEmpleado, String tipo, PayrollCalculator calc, Money aporteFondo) {
        return new Payslip(
                nombreEmpleado,
                tipo,
                calc.gross(),
                calc.benefits(),
                calc.deductions(),
                calc.net(),
                (aporteFondo == null) ? Money.of(0) : aporteFondo
        );
    }
}
