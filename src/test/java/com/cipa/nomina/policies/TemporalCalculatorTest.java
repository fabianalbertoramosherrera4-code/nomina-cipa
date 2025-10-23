package com.cipa.nomina.policies;

import com.cipa.nomina.util.Money;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TemporalCalculatorTest {

    @Test
    void sinBeneficiosConDeduccionesYBrutoIgualAlSalario() {
        var calc = new TemporalCalculator(Money.of(1_800_000), 0.522);
        assertEquals(Money.of(1_800_000), calc.gross());
        assertEquals(Money.of(0), calc.benefits());
        var deds = Money.of(1_800_000).percent(4.0)
                .plus(Money.of(1_800_000).percent(0.522));
        assertEquals(deds, calc.deductions());
    }
}
