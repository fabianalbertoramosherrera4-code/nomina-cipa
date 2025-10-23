package com.cipa.nomina.policies;

import com.cipa.nomina.exceptions.BusinessException;
import com.cipa.nomina.util.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PorComisionCalculatorTest {

    @Test
    void aplicaComisionYBonoPorVentasAltas() {
        var calc = new PorComisionCalculator(Money.of(2_000_000), Money.of(25_000_000), 5.0, 0.522);
        assertEquals(Money.of(4_000_000), calc.gross()); // 2M + 5%*25M + 3%*25M
        assertEquals(Money.of(1_000_000), calc.benefits());
        var deds = Money.of(4_000_000).percent(4.0)
                .plus(Money.of(4_000_000).percent(0.522));
        assertEquals(deds, calc.deductions());
    }

    @Test
    void ventasNegativasLanzanExcepcion() {
        assertThrows(BusinessException.class, () ->
                new PorComisionCalculator(Money.of(1_000_000), Money.of(-1), 5.0, 0.522));
    }
}

