package ar.edu.unlar.prog3.tpcomparablecomparator;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AntiPatronRestaTest {

    // Un estudiante con la edad máxima posible y otro con edad negativa.
    private final Estudiante mayor =
            new Estudiante("LU-A", "Edad Máxima", 7.0, Integer.MAX_VALUE, 10);
    private final Estudiante menor =
            new Estudiante("LU-B", "Edad Mínima", 7.0, -1, 10);

    @Test
    @DisplayName("La resta produce un resultado INCORRECTO por overflow")
    void laRestaFallaPorOverflow() {
        // ❌ Anti-patrón: el truco de la resta
        Comparator<Estudiante> restaTramposa =
                (e1, e2) -> e1.getEdad() - e2.getEdad();

        int resultado = restaTramposa.compare(mayor, menor);

        // mayor.edad (MAX_VALUE) > menor.edad (-1) => debería dar POSITIVO.
        // Pero por overflow da NEGATIVO: el contrato se rompe.
        assertTrue(resultado < 0,
                "Por overflow la resta da negativo aunque MAX_VALUE > -1: " + resultado);
    }

    @Test
    @DisplayName("Integer.compare produce el orden CORRECTO")
    void integerCompareFunciona() {
        // ✅ Forma correcta
        Comparator<Estudiante> correcto =
                (e1, e2) -> Integer.compare(e1.getEdad(), e2.getEdad());

        int resultado = correcto.compare(mayor, menor);

        // mayor.edad (MAX_VALUE) > menor.edad (-1) => POSITIVO, como corresponde.
        assertTrue(resultado > 0,
                "Integer.compare respeta el contrato: " + resultado);
    }
}