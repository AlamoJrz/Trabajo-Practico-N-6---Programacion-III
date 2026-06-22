package ar.edu.unlar.prog3.tpcomparablecomparator.exception;

import java.util.Collection;

public record ErrorResponse(
        String error,
        String criterioRecibido,
        Collection<String> criteriosAceptados) {
}