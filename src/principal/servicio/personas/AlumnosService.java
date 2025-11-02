package principal.servicio.personas;

import java.util.ArrayList;
import java.util.List;

import principal.entidades.espacios.Clase;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Director;

public class AlumnosService {
	
	public static List<Alumno> generarAlumnos(Director director, List<Clase> clases, int capacidadMaxima) {
        List<Alumno> alumnos = new ArrayList<>();

        // Nombres y apellidos para generar alumnos
        String[] nombres = {"Miguel", "Lucía", "Carlos", "Sofía", "Pedro", "Ana", "Jorge", "Laura", "Diego", "Elena"};
        String[] apellidos = {"Pérez", "García", "López", "Martínez", "Sánchez", "Ramírez", "Torres", "Flores", "Vargas", "Gómez"};

        int contadorId = 1; // Empezamos IDs desde 1

        int totalClases = clases.size();
        int alumnosPorClase = (capacidadMaxima - 1) / totalClases; // -1 si descontamos director

        for (int i = 0; i < totalClases; i++) {
            Clase clase = clases.get(i);

            for (int j = 0; j < alumnosPorClase; j++) {
                String nombre = nombres[(contadorId - 1) % nombres.length];
                String apellido = apellidos[(contadorId - 1) % apellidos.length];

                Alumno alumno = Alumno.builder()
                        .id(contadorId)
                        .nombre(nombre)
                        .apellido(apellido)
                        .edad(6 + clase.getGrado() + (j % 3))
                        .grado(clase.getGrado())
                        .seccion(clase.getSeccion())
                        .usuario(nombre.toLowerCase() + clase.getGrado())
                        .password(apellido.toLowerCase() + contadorId)
                        .build();

                // Añadir alumno a la lista general
                alumnos.add(alumno);

                // Añadir alumno a la clase correspondiente
                clase.getAlumnos().add(alumno);

                // Mostrar usuario y contraseña
//                System.out.println("Alumno generado: " + alumno.getNombre() + " " + alumno.getApellido() +
//                        " | Usuario: " + alumno.getUsuario() + " | Contraseña: " + alumno.getPassword());

                contadorId++;
            }
        }

        return alumnos;
    }
	
//	Alumno generado: Ana Ramírez | Usuario: ana6 | Contraseña: ramírez86
//	Alumno generado: Jorge Torres | Usuario: jorge6 | Contraseña: torres87
//	Alumno generado: Laura Flores | Usuario: laura6 | Contraseña: flores88
//	Alumno generado: Diego Vargas | Usuario: diego6 | Contraseña: vargas89
//	Alumno generado: Elena Gómez | Usuario: elena6 | Contraseña: gómez90

}
