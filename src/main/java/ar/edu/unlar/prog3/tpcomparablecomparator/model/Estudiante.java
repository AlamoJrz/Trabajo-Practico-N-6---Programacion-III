package ar.edu.unlar.prog3.tpcomparablecomparator.model;

/**
 * Clase de dominio del TP.
 *
 * Implementa Comparable para definir su ORDEN NATURAL.
 * Decisión de diseño (Ej. 2): el orden natural es por promedio DESCENDENTE
 * (de mayor a menor mérito académico), porque es el orden "obvio" para un
 * ranking de estudiantes. Otros criterios se modelan con Comparator externos.
 */
public class Estudiante implements Comparable<Estudiante> {

    private String legajo;
    private String nombre;
    private double promedio;
    private int edad;
    private int cantidadMateriasAprobadas;

    public Estudiante() {
    }

    public Estudiante(String legajo, String nombre, double promedio,
                      int edad, int cantidadMateriasAprobadas) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.promedio = promedio;
        this.edad = edad;
        this.cantidadMateriasAprobadas = cantidadMateriasAprobadas;
    }

    /**
     * Orden natural: promedio descendente.
     * Usa Double.compare (NUNCA la resta) para respetar el contrato de compareTo.
     * Se compara "otro" contra "this" para invertir el orden a descendente.
     */
    @Override
    public int compareTo(Estudiante otro) {
        return Double.compare(otro.promedio, this.promedio);
    }

    public String getLegajo() {
        return legajo;
    }

    public void setLegajo(String legajo) {
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getCantidadMateriasAprobadas() {
        return cantidadMateriasAprobadas;
    }

    public void setCantidadMateriasAprobadas(int cantidadMateriasAprobadas) {
        this.cantidadMateriasAprobadas = cantidadMateriasAprobadas;
    }

    @Override
    public String toString() {
        return String.format(
                "Estudiante{legajo='%s', nombre='%s', promedio=%.1f, edad=%d, materiasAprobadas=%d}",
                legajo, nombre, promedio, edad, cantidadMateriasAprobadas);
    }
}