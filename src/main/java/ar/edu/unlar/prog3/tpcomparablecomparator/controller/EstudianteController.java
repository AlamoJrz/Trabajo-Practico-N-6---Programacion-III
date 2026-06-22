package ar.edu.unlar.prog3.tpcomparablecomparator.controller;

import ar.edu.unlar.prog3.tpcomparablecomparator.config.DataLoader;
import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import ar.edu.unlar.prog3.tpcomparablecomparator.service.EstudianteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Ejercicio 7: endpoint REST.
 *
 * GET /api/estudiantes?sortBy=promedio&order=asc
 *
 * El controller está LIMPIO: no decide qué comparator usar (eso vive en el
 * service) ni maneja el error de criterio inválido (eso vive en el
 * GlobalExceptionHandler). Solo obtiene los datos, delega el orden y devuelve.
 */
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;
    private final DataLoader dataLoader;

    public EstudianteController(EstudianteService estudianteService, DataLoader dataLoader) {
        this.estudianteService = estudianteService;
        this.dataLoader = dataLoader;
    }

    @GetMapping
    public List<Estudiante> obtenerEstudiantes(
            @RequestParam(defaultValue = "promedio") String sortBy,
            @RequestParam(defaultValue = "asc") String order) {

        List<Estudiante> estudiantes = dataLoader.getEstudiantes();
        return estudianteService.ordenar(estudiantes, sortBy, order);
    }
}