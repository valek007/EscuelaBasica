package principal.entidades.evaluaciones;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import principal.entidades.personas.Alumno;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Calificacion {
    private Alumno alumno;
    private Asignatura asignatura;
    private double nota;
}
