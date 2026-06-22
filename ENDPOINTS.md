# Endpoints para probar (TP Comparable/Comparator)

http://localhost:8080/api/estudiantes

http://localhost:8080/api/estudiantes?sortBy=promedio&order=asc

http://localhost:8080/api/estudiantes?sortBy=promedio&order=desc

http://localhost:8080/api/estudiantes?sortBy=edad&order=asc

http://localhost:8080/api/estudiantes?sortBy=edad&order=desc

http://localhost:8080/api/estudiantes?sortBy=nombre&order=asc

http://localhost:8080/api/estudiantes?sortBy=nombre&order=desc

http://localhost:8080/api/estudiantes?sortBy=materiasAprobadas&order=asc

http://localhost:8080/api/estudiantes?sortBy=materiasAprobadas&order=desc

http://localhost:8080/api/estudiantes?sortBy=legajo&order=asc

## Para ver que el manejo de errores funciona


http://localhost:8080/api/estudiantes?sortBy=banana

Ahí tiene que aparecer el criterio que mandó mal y la lista de los que sí están permitidos.

## Resumen de los parámetros

- `sortBy`: promedio / edad / nombre / materiasAprobadas / legajo
- `order`: asc / desc
