package principal.entidades.espacios;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import principal.entidades.evaluaciones.Calificacion;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Director;
import principal.entidades.personas.Profesor;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Escuela {

    private String nombreEscuela;
    private int capacidadMaxima;
    private Director director;
    private List<Alumno> alumnos;
    private List<Profesor> profesores;
    private List<Clase> clases;
    private List<Calificacion> calificaciones; // NUEVO

    public void agregarAlumno(Alumno a) { alumnos.add(a); }
    public void agregarProfesor(Profesor p) { profesores.add(p); }
    public int obtenerNumeroAlumnos() { return alumnos.size(); }
    public int obtenerNumeroProfesores() { return profesores.size(); }
}