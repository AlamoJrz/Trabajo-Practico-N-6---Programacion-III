package ar.edu.unlar.prog3.tpcomparablecomparator.comparator;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;

import java.util.Comparator;

public class EstudiantePorNombreComparator implements Comparator<Estudiante> {

    @Override
    public int compare(Estudiante e1, Estudiante e2) {
        return e1.getNombre().compareTo(e2.getNombre());
    }
}