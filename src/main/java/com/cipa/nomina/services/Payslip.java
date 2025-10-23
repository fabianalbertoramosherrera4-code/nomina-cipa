package com.cipa.nomina.services;

import com.cipa.nomina.util.Money;

public class Payslip {
    private final String empleado;
    private final String tipo;
    private final Money bruto;
    private final Money beneficios;
    private final Money deducciones;
    private final Money neto;
    private final Money aporteFondoAhorro;

    public Payslip(String empleado, String tipo, Money bruto, Money beneficios, Money deducciones, Money neto, Money aporteFondoAhorro) {
        this.empleado = empleado;
        this.tipo = tipo;
        this.bruto = bruto;
        this.beneficios = beneficios;
        this.deducciones = deducciones;
        this.neto = neto;
        this.aporteFondoAhorro = (aporteFondoAhorro == null) ? Money.of(0) : aporteFondoAhorro;
    }

    public String empleado() { return empleado; }
    public String tipo() { return tipo; }
    public Money bruto() { return bruto; }
    public Money beneficios() { return beneficios; }
    public Money deducciones() { return deducciones; }
    public Money neto() { return neto; }
    public Money aporteFondoAhorro() { return aporteFondoAhorro; }
}

