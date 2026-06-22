package ar.edu.unlar.prog3.tpcomparablecomparator.demo;

import ar.edu.unlar.prog3.tpcomparablecomparator.comparator.EstudiantePorMateriasAprobadasComparator;
import ar.edu.unlar.prog3.tpcomparablecomparator.comparator.EstudiantePorNombreComparator;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import java.util.Comparator;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DemoComparaciones {

    public static void main(String[] args) {
        List<Estudiante> lista = new ArrayList<>();
        lista.add(new Estudiante("LU-2024-001", "Martín Quiroga", 8.5, 22, 18));
        lista.add(new Estudiante("LU-2024-002", "Valeria Díaz", 8.5, 20, 15));
        lista.add(new Estudiante("LU-2024-003", "Facundo Castro", 7.2, 24, 22));
        lista.add(new Estudiante("LU-2024-004", "Camila Torres", 9.1, 21, 24));
        lista.add(new Estudiante("LU-2024-006", "Agustina López", 6.8, 19, 10));

        // ===================== EJERCICIO 1 =====================
        // Con Estudiante SIN implementar Comparable, esta línea NO compila.
        // El error de compilación (no de ejecución) es:
        //
        // Bound mismatch: The generic method sort(List<T>) of type Collections
        // is not applicable for the arguments (ArrayList<Estudiante>). The
        // inferred type Estudiante is not a valid substitute for the bounded
        // parameter <T extends Comparable<? super T>>

        // ===================== EJERCICIO 2 =====================
        // Orden natural (Comparable): promedio descendente. Mostramos antes y después.
        System.out.println("=== ANTES de ordenar ===");
        lista.forEach(System.out::println);

        Collections.sort(lista); // usa compareTo(): promedio de mayor a menor

        System.out.println("\n=== DESPUÉS de ordenar (promedio descendente) ===");
        lista.forEach(System.out::println);

        // ===================== EJERCICIO 4 =====================
        // Comparators clásicos pasados como 2do argumento de sort().
        Collections.sort(lista, new EstudiantePorMateriasAprobadasComparator());
        System.out.println("\n=== Ordenado por materias aprobadas (ascendente) ===");
        lista.forEach(System.out::println);

        Collections.sort(lista, new EstudiantePorNombreComparator());
        System.out.println("\n=== Ordenado por nombre (alfabético) ===");
        lista.forEach(System.out::println);

        // ===================== EJERCICIO 5 =====================
        // Comparators modernos (Java 8+)

        // 1) Lambda explícita: por materias aprobadas ascendente
        Comparator<Estudiante> porMateriasLambda =
                (e1, e2) -> Integer.compare(
                        e1.getCantidadMateriasAprobadas(),
                        e2.getCantidadMateriasAprobadas());
        lista.sort(porMateriasLambda);
        System.out.println("\n=== (5.1) Lambda: materias ascendente ===");
        lista.forEach(System.out::println);

        // 2) Comparator.comparing() + method reference
        Comparator<Estudiante> porMateriasMethodRef =
                Comparator.comparing(Estudiante::getCantidadMateriasAprobadas);
        lista.sort(porMateriasMethodRef);
        System.out.println("\n=== (5.2) comparing() + method reference: materias ascendente ===");
        lista.forEach(System.out::println);

        // 3) thenComparing(): promedio descendente y, si empatan, nombre ascendente
        Comparator<Estudiante> porPromedioDescLuegoNombre =
                Comparator.comparing(Estudiante::getPromedio).reversed()
                        .thenComparing(Estudiante::getNombre);
        lista.sort(porPromedioDescLuegoNombre);
        System.out.println("\n=== (5.3) thenComparing: promedio desc, desempata por nombre ===");
        lista.forEach(System.out::println);

        // 4) reversed(): a partir de promedio descendente, generar promedio ascendente
        Comparator<Estudiante> porPromedioDesc =
                Comparator.comparing(Estudiante::getPromedio).reversed();
        Comparator<Estudiante> porPromedioAsc = porPromedioDesc.reversed();
        lista.sort(porPromedioAsc);
        System.out.println("\n=== (5.4) reversed: promedio ascendente ===");
        lista.forEach(System.out::println);

    }
}