package com.cipa.nomina;

import com.cipa.nomina.policies.*;
import com.cipa.nomina.services.PayrollService;
import com.cipa.nomina.services.Payslip;
import com.cipa.nomina.util.Money;

public class NominaCipa {
    public static void main(String[] args) {
        double arlRatePct = 0.522; // ajustable

        PayrollService service = new PayrollService();

        var asal = new AsalariadoCalculator(Money.of(3_000_000), 6, arlRatePct);
        Payslip p1 = service.generar("Ana Perez", "ASALARIADO", asal, Money.of(0));
        imprimir(p1);

        var hrs = new PorHorasCalculator(45, Money.of(50_000), 2, true, arlRatePct);
        Payslip p2 = service.generar("Luis Diaz", "POR_HORAS", hrs, hrs.employerSavingsFund());
        imprimir(p2);

        var com = new PorComisionCalculator(Money.of(2_000_000), Money.of(25_000_000), 5.0, arlRatePct);
        Payslip p3 = service.generar("Marta Rios", "POR_COMISION", com, Money.of(0));
        imprimir(p3);

        var tmp = new TemporalCalculator(Money.of(1_800_000), arlRatePct);
        Payslip p4 = service.generar("Carlos Gil", "TEMPORAL", tmp, Money.of(0));
        imprimir(p4);
    }

    private static void imprimir(Payslip p) {
        System.out.println("---- DESPRENDIBLE ----");
        System.out.println("Empleado: " + p.empleado() + " [" + p.tipo() + "]");
        System.out.println("Bruto: " + p.bruto());
        System.out.println("Beneficios: " + p.beneficios());
        System.out.println("Deducciones: " + p.deducciones());
        System.out.println("Neto: " + p.neto());
        if (p.aporteFondoAhorro().toDouble() > 0) {
            System.out.println("Aporte Fondo Ahorro (empresa): " + p.aporteFondoAhorro());
        }
        System.out.println();
    }
}
