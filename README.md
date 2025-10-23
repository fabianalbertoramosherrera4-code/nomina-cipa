# Nómina CIPA — POO + SOLID + JUnit

Sistema de nómina con 4 tipos de empleados:
- **Asalariado** (bono antigüedad >5 años + bono alimentación)
- **Por horas** (40h normales + extras 1.5x; fondo de ahorro 2% si >1 año y acepta)
- **Por comisión** (comisión % sobre ventas + bono 3% si ventas > 20M + bono alimentación)
- **Temporal** (solo salario, sin bonos)

### Reglas de negocio (simplificadas)
- **Deducciones:** 4% (salud + pensión) + **ARL** configurable (por defecto 0.522%).
- **Beneficios fijos:** bono de alimentación $1'000.000 (asalariado y comisión).
- **Value Object:** `Money` para evitar errores de precisión.

### Diseño (SOLID)
- **Strategy:** `PayrollCalculator` y calculadoras por tipo.
- **DIP:** `PayrollService` depende de la interfaz, no de implementaciones.
- **SRP:** Cada calculadora hace un cálculo específico.
- **Clean Code:** Nombres claros, políticas centralizadas, validaciones explícitas y tests.

## Requisitos
- Java 17
- Maven 3.9+

## Ejecutar
```bash
mvn clean package

