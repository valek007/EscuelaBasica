package principal.servicio.espacios;

import java.util.ArrayList;
import java.util.List;

import principal.entidades.espacios.Clase;
import principal.entidades.evaluaciones.Asignatura;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Profesor;

public class ClasesService {

    /** Genera clases vacías (sin alumnos aún) */
    public static List<Clase> generarClasesVacias(List<Profesor> profesores,
                                                  List<Asignatura> asignaturas) {
        List<Clase> clases = new ArrayList<>();
        char[] secciones = {'A', 'B', 'C'};
        int profIndex = 0;

        for (int grado = 1; grado <= 6; grado++) {
            for (char seccion : secciones) {
                int end = Math.min(profIndex + 3, profesores.size());
                List<Profesor> profesoresClase = new ArrayList<>(profesores.subList(profIndex, end));
                profIndex = (profIndex + 3) % Math.max(profesores.size(), 1);

                Clase clase = new Clase(grado, seccion, 
                        new ArrayList<>(asignaturas),
                        profesoresClase,
                        new ArrayList<>()); // ← sin alumnos todavía
                clases.add(clase);
            }
        }
        return clases;
    }

    /** Asigna los alumnos generados a sus clases correspondientes */
    public static void asignarAlumnosAClases(List<Clase> clases, List<Alumno> alumnos) {
        if (clases == null || clases.isEmpty() || alumnos == null || alumnos.isEmpty()) return;

        // Limpia las listas de alumnos previas
        for (Clase clase : clases) {
            clase.getAlumnos().clear();
        }

        // Asigna cada alumno a su clase correspondiente según grado y sección
        for (Alumno alumno : alumnos) {
            Clase claseCorrespondiente = clases.stream()
                    .filter(c -> c.getGrado() == alumno.getGrado() && c.getSeccion() == alumno.getSeccion())
                    .findFirst()
                    .orElse(null);

            if (claseCorrespondiente != null) {
                claseCorrespondiente.getAlumnos().add(alumno);
            } else {
                // Si no encuentra clase exacta (caso raro), asigna al primer grado igual
                clases.stream()
                        .filter(c -> c.getGrado() == alumno.getGrado())
                        .findFirst()
                        .ifPresent(c -> c.getAlumnos().add(alumno));
            }
        }
    }

}
