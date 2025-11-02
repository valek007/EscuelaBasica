package principal.servicio.espacios;

import java.util.List;

import principal.entidades.espacios.Clase;
import principal.entidades.espacios.Escuela;
import principal.entidades.evaluaciones.Asignatura;
import principal.entidades.evaluaciones.Calificacion;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Director;
import principal.entidades.personas.Profesor;
import principal.servicio.evaluaciones.AsignaturasService;
import principal.servicio.evaluaciones.CalificacionesService;
import principal.servicio.personas.AlumnosService;
import principal.servicio.personas.ProfesoresService;

public class EscuelaService {

    private final Escuela escuela;
    private final List<Profesor> profesoresPorDefecto;
    private final List<Alumno> alumnosPorDefecto;
    private final List<Asignatura> asignaturas;
    private final List<Clase> clases;
    private final List<Calificacion> calificaciones;
    private final Director directorPorDefecto;

    public EscuelaService() {
        // 1. Director
        this.directorPorDefecto = generarDirector();

        // 2. Profesores
        this.profesoresPorDefecto = ProfesoresService.generarProfesores();

        // 3. Asignaturas
        this.asignaturas = AsignaturasService.generarAsignaturas();

        // 4. Clases vacías
        this.clases = ClasesService.generarClasesVacias(profesoresPorDefecto, asignaturas);

        // 5. Alumnos (ahora que ya existen las clases)
        this.alumnosPorDefecto = AlumnosService.generarAlumnos(directorPorDefecto, clases, 100);

        // 🟩 6. Distribuir los alumnos en las clases según grado y sección
        ClasesService.asignarAlumnosAClases(clases, alumnosPorDefecto);

        // 7. Calificaciones
        this.calificaciones = CalificacionesService.generarCalificaciones(alumnosPorDefecto, asignaturas);

        // 8. Crear escuela
        this.escuela = new Escuela("Mi Escuela", 100, directorPorDefecto,
                alumnosPorDefecto, profesoresPorDefecto, clases, calificaciones);
    }

    public static Director generarDirector() {
        return Director.builder()
                .id(1)
                .nombre("Carlos")
                .apellido("Gonzalez")
                .edad(50)
                .usuario("carlos50")
                .password("gonzalez1")
                .build();
    }

    // --- Getters ---
    public Escuela getEscuela() { return escuela; }
    public List<Asignatura> getAsignaturas() { return asignaturas; }
    public List<Clase> getClases() { return clases; }
    public List<Alumno> getAlumnos() { return alumnosPorDefecto; }
    public List<Profesor> getProfesores() { return profesoresPorDefecto; }
    public List<Calificacion> getCalificaciones() { return calificaciones; }
    public Director getDirector() { return directorPorDefecto; }
}
