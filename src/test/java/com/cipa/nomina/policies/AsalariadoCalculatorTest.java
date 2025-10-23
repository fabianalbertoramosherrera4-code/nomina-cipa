package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AsalariadoCalculatorTest {

    @Test
    void calculaBrutoBeneficiosDeduccionesYNeto() {
        var calc = new AsalariadoCalculator(Money.of(3_000_000), 6, 0.522);

        assertEquals(Money.of(3_300_000), calc.gross());
        assertEquals(Money.of(1_000_000), calc.benefits());

        var deds = Money.of(3_300_000).percent(4.0)
                .plus(Money.of(3_300_000).percent(0.522));

        assertEquals(deds, calc.deductions());

        var net = calc.gross().plus(calc.benefits()).minus(calc.deductions());
        assertEquals(net, calc.net());
    }
}
