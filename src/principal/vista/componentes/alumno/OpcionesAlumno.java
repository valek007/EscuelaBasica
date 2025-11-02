package principal.vista.componentes.alumno;

import java.util.List;

import principal.entidades.espacios.Clase;
import principal.entidades.espacios.Escuela;
import principal.entidades.evaluaciones.Calificacion;
import principal.entidades.personas.Alumno;
import principal.servicio.evaluaciones.CalificacionesService;
import principal.vista.componentes.Menu;

public class OpcionesAlumno {

    public void verCalificaciones(Alumno alumno, Escuela escuela) {
        System.out.println(Menu.LINEA);
        System.out.println("📘 CALIFICACIONES DE " + alumno.getNombre().toUpperCase() + " " + alumno.getApellido().toUpperCase());
        System.out.println(Menu.LINEA);

        List<Calificacion> misCalificaciones =
                CalificacionesService.obtenerCalificacionesPorAlumno(alumno, escuela.getCalificaciones());

        if (misCalificaciones.isEmpty()) {
            System.out.println("⚠️ No hay calificaciones registradas para este alumno.");
        } else {
            double total = 0;
            System.out.println("Asignatura        | Nota");
            System.out.println("-----------------|------");
            for (Calificacion c : misCalificaciones) {
                System.out.printf("%-17s | %.1f%n", c.getAsignatura().getNombre(), c.getNota());
                total += c.getNota();
            }
            double promedio = total / misCalificaciones.size();
            System.out.println("-----------------|------");
            System.out.printf("Promedio general  | %.2f%n", promedio);
        }

        System.out.println(Menu.LINEA);
    }

    public void verCompañerosClase(Alumno alumno, Escuela escuela) {
        System.out.println(Menu.LINEA);
        System.out.println("👥 COMPAÑEROS DE CLASE DE " + alumno.getNombre().toUpperCase() + " " + alumno.getApellido().toUpperCase());
        System.out.println(Menu.LINEA);

        // Buscar la clase del alumno
        Clase claseAlumno = escuela.getClases().stream()
                .filter(c -> c.getGrado() == alumno.getGrado() && c.getSeccion() == alumno.getSeccion())
                .findFirst()
                .orElse(null);

        if (claseAlumno == null || claseAlumno.getAlumnos().size() <= 1) {
            System.out.println("No hay compañeros en tu clase aún.");
            System.out.println(Menu.LINEA);
            return;
        }

        // Encabezado de la tabla
        System.out.println("ID   | Nombre          | Apellido        | Edad");
        System.out.println("-----|-----------------|-----------------|-----");

        // Cuerpo de la tabla (sin incluir al propio alumno)
        for (Alumno comp : claseAlumno.getAlumnos()) {
            if (!comp.equals(alumno)) {
                System.out.printf("%-4d | %-15s | %-15s | %-3d%n",
                        comp.getId(),
                        comp.getNombre(),
                        comp.getApellido(),
                        comp.getEdad());
            }
        }

        // Pie de la tabla
        System.out.println("-----|-----------------|-----------------|-----");
        System.out.println(Menu.LINEA);
    }
}

