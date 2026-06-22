package ar.edu.unlar.prog3.tpcomparablecomparator.comparator;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.Comparator;

/**
 * Ejercicio 4: ordena por cantidadMateriasAprobadas ascendente.
 * Usa Integer.compare (no resta) para respetar el contrato.
 */
public class EstudiantePorMateriasAprobadasComparator implements Comparator<Estudiante> {

    @Override
    public int compare(Estudiante e1, Estudiante e2) {
        return Integer.compare(
                e1.getCantidadMateriasAprobadas(),
                e2.getCantidadMateriasAprobadas());
    }
}