package principal.servicio.evaluaciones;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import principal.entidades.evaluaciones.Asignatura;
import principal.entidades.evaluaciones.Calificacion;
import principal.entidades.personas.Alumno;

public class CalificacionesService {

    private static final Random random = new Random();

    public static List<Calificacion> generarCalificaciones(List<Alumno> alumnos, List<Asignatura> asignaturas) {
        List<Calificacion> calificaciones = new ArrayList<>();

        for (Alumno alumno : alumnos) {
            for (Asignatura asignatura : asignaturas) {
                double nota = 3 + random.nextDouble() * 7; // genera entre 3.0 y 10.0
                calificaciones.add(new Calificacion(alumno, asignatura, Math.round(nota * 10.0) / 10.0));
            }
        }

        return calificaciones;
    }

    public static List<Calificacion> obtenerCalificacionesPorAlumno(Alumno alumno, List<Calificacion> todas) {
        return todas.stream()
                .filter(c -> c.getAlumno().equals(alumno))
                .toList();
    }
}
