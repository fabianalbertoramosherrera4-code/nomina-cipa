package com.cipa.nomina.policies;

import com.cipa.nomina.exceptions.BusinessException;
import com.cipa.nomina.util.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PorHorasCalculatorTest {

    @Test
    void calculaNormalesExtrasDeduccionesYFondo() {
        var calc = new PorHorasCalculator(45, Money.of(50_000), 2, true, 0.522);
        assertEquals(Money.of(2_375_000), calc.gross()); // 40*50k + 5*75k
        assertEquals(Money.of(0), calc.benefits());
        var deds = Money.of(2_375_000).percent(4.0)
                .plus(Money.of(2_375_000).percent(0.522));
        assertEquals(deds, calc.deductions());
        assertEquals(Money.of(47_500), calc.employerSavingsFund()); // 2% del bruto
    }

    @Test
    void horasNegativasLanzanExcepcion() {
        assertThrows(BusinessException.class, () ->
                new PorHorasCalculator(-1, Money.of(10_000), 0, false, 0.522));
    }
}
