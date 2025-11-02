package principal.entidades.espacios;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import principal.entidades.evaluaciones.Asignatura;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Profesor;

@Getter @Setter
@AllArgsConstructor
@ToString
public class Clase {
    private int grado;
    private char seccion;
    private List<Asignatura> asignaturas = new ArrayList<>();
    private List<Profesor> profesores = new ArrayList<>();
    private List<Alumno> alumnos = new ArrayList<>();
}
