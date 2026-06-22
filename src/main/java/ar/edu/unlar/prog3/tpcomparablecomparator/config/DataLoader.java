package ar.edu.unlar.prog3.tpcomparablecomparator.config;

import ar.edu.unlar.prog3.tpcomparablecomparator.model.Estudiante;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Punto 5.2 del TP: repositorio en memoria.
 *
 * Precarga los 10 estudiantes al levantar la app mediante @PostConstruct.
 * Los datos tienen empates intencionales en promedio y edad, para que se vea
 * el efecto de thenComparing() al desempatar.
 */
@Component
public class DataLoader {

    private final List<Estudiante> estudiantes = new ArrayList<>();

    @PostConstruct
    public void cargarDatos() {
        estudiantes.add(new Estudiante("LU-2024-001", "Alamo Alejo", 8.5, 22, 18));
        estudiantes.add(new Estudiante("LU-2024-002", "Espejo Dalma", 8.5, 20, 15));   // empata promedio con Martín
        estudiantes.add(new Estudiante("LU-2024-003", "Medina Lucas", 7.2, 24, 22));
        estudiantes.add(new Estudiante("LU-2024-004", "Rey de ancasti", 9.1, 21, 24));
        estudiantes.add(new Estudiante("LU-2024-005", "Lucas González", 9.1, 23, 24)); // empata promedio con Camila
        estudiantes.add(new Estudiante("LU-2024-006", "Agustina López", 6.8, 19, 10));
        estudiantes.add(new Estudiante("LU-2024-007", "Nahuel Herrera", 7.5, 22, 14));  // empata edad con Martín
        estudiantes.add(new Estudiante("LU-2024-008", "Mercado Alejandro", 8.9, 25, 20));
        estudiantes.add(new Estudiante("LU-2024-009", "Tomás Sosa", 6.5, 20, 12));      // empata edad con Valeria
        estudiantes.add(new Estudiante("LU-2024-010", "Lucía Fernández", 7.8, 21, 16)); // empata edad con Camila y Lucas
    }

    /**
     * Devuelve una COPIA defensiva de la lista, para que el service pueda
     * ordenarla sin alterar el orden de carga original.
     */
    public List<Estudiante> getEstudiantes() {
        return new ArrayList<>(estudiantes);
    }
}