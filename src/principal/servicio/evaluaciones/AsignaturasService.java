package principal.servicio.evaluaciones;

import java.util.List;

import principal.entidades.evaluaciones.Asignatura;

public class AsignaturasService {

    public static List<Asignatura> generarAsignaturas() {
        return List.of(
            new Asignatura("Matemáticas", 5),
            new Asignatura("Lengua", 4),
            new Asignatura("Ciencias", 4),
            new Asignatura("Historia", 3),
            new Asignatura("Educación Física", 2),
            new Asignatura("Arte", 2),
            new Asignatura("Música", 2)
        );
    }
}
