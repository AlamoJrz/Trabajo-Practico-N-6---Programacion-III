package ar.edu.unlar.prog3.tpcomparablecomparator.service;

import ar.edu.unlar.prog3.tpcomparablecomparator.exception.CriterioOrdenamientoInvalidoException;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Ejercicio 8: Service con patrón Strategy.
 *
 * En lugar de un switch / if-else, las estrategias de ordenamiento se registran
 * en un Map<String, Comparator<Estudiante>>. Elegir el criterio es buscar en el
 * mapa: polimorfismo en acción, sin lógica condicional.
 *
 * Se usa LinkedHashMap para preservar el orden de inserción de las claves
 * (útil al exponer "criteriosAceptados" en el mensaje de error).
 */
@Service
public class EstudianteService {

    private final Map<String, Comparator<Estudiante>> comparadores = new LinkedHashMap<>();

    public EstudianteService() {
        // Estrategias registradas con Comparator.comparing() + method references.
        comparadores.put("promedio",
                Comparator.comparingDouble(Estudiante::getPromedio));
        comparadores.put("edad",
                Comparator.comparingInt(Estudiante::getEdad));
        comparadores.put("nombre",
                Comparator.comparing(Estudiante::getNombre));
        comparadores.put("materiasAprobadas",
                Comparator.comparingInt(Estudiante::getCantidadMateriasAprobadas));
        comparadores.put("legajo",
                Comparator.comparing(Estudiante::getLegajo));
    }

    /**
     * Ordena la lista recibida según el criterio (sortBy) y la dirección (order).
     *
     * - Busca el comparator en el mapa; si no existe, lanza la excepción que
     *   el handler convierte en HTTP 400.
     * - Aplica reversed() si order es "desc".
     * - Agrega un desempate predecible por legajo (siempre ascendente).
     * - No modifica la lista original: trabaja sobre una copia.
     */
    public List<Estudiante> ordenar(List<Estudiante> lista, String sortBy, String order) {
        Comparator<Estudiante> comparador = comparadores.get(sortBy);

        if (comparador == null) {
            throw new CriterioOrdenamientoInvalidoException(sortBy, comparadores.keySet());
        }

        if ("desc".equalsIgnoreCase(order)) {
            comparador = comparador.reversed();
        }

        // Tie-breaker por defecto: legajo ascendente (orden estable y predecible).
        comparador = comparador.thenComparing(Estudiante::getLegajo);

        List<Estudiante> copia = new ArrayList<>(lista);
        copia.sort(comparador);
        return copia;
    }

    public Set<String> getCriteriosAceptados() {
        return comparadores.keySet();
    }
}