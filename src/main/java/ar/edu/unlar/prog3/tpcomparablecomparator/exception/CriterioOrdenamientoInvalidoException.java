package ar.edu.unlar.prog3.tpcomparablecomparator.exception;

import java.util.Set;

public class CriterioOrdenamientoInvalidoException extends RuntimeException {

    private final String criterioRecibido;
    private final Set<String> criteriosAceptados;

    public CriterioOrdenamientoInvalidoException(String criterioRecibido,
                                                 Set<String> criteriosAceptados) {
        super("Criterio de ordenamiento no válido: " + criterioRecibido);
        this.criterioRecibido = criterioRecibido;
        this.criteriosAceptados = criteriosAceptados;
    }

    public String getCriterioRecibido() {
        return criterioRecibido;
    }

    public Set<String> getCriteriosAceptados() {
        return criteriosAceptados;
    }
}
