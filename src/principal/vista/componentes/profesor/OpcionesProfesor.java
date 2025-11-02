package principal.vista.componentes.profesor;

import java.util.List;
import java.util.Scanner;

import principal.entidades.espacios.Clase;
import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Profesor;
import principal.vista.componentes.Menu;

public class OpcionesProfesor {

    public void verClasesAsignadas(Escuela escuela, Profesor profesor) {
        List<Clase> clasesAsignadas = escuela.getClases();

        System.out.println(Menu.LINEA);
        System.out.println("📚 CLASES ASIGNADAS A " + profesor.getNombre().toUpperCase());
        System.out.println(Menu.LINEA);

        boolean tieneClases = false;
        for (Clase clase : clasesAsignadas) {
            if (clase.getProfesores().contains(profesor)) {
                System.out.printf("- Grado %d, Sección %c%n", clase.getGrado(), clase.getSeccion());
                tieneClases = true;
            }
        }

        if (!tieneClases) {
            System.out.println("No hay clases asignadas.");
        }

        System.out.println(Menu.LINEA);
    }

    public void verAlumnosClases(Escuela escuela, Profesor profesor) {
        List<Clase> clasesAsignadas = escuela.getClases();

        System.out.println(Menu.LINEA);
        System.out.println("👨‍🎓 ALUMNOS EN LAS CLASES DE " + profesor.getNombre().toUpperCase());
        System.out.println(Menu.LINEA);

        boolean tieneAlumnos = false;
        for (Clase clase : clasesAsignadas) {
            if (clase.getProfesores().contains(profesor)) {
                System.out.printf("Grado %d, Sección %c%n", clase.getGrado(), clase.getSeccion());

                if (clase.getAlumnos().isEmpty()) {
                    System.out.println("  (No hay alumnos en esta clase)");
                } else {
                    System.out.println("  ID   | Nombre           | Apellido        | Edad");
                    System.out.println("  -----------------------------------------------");
                    for (Alumno alumno : clase.getAlumnos()) {
                        System.out.printf("  %-4d | %-15s | %-15s | %-3d%n",
                                alumno.getId(),
                                alumno.getNombre(),
                                alumno.getApellido(),
                                alumno.getEdad());
                        tieneAlumnos = true;
                    }
                }
                System.out.println();
            }
        }

        if (!tieneAlumnos) {
            System.out.println("No hay alumnos asignados a tus clases.");
        }

        System.out.println(Menu.LINEA);
    }

    public void modificarInformacionProfesor(Scanner scanner, Profesor profesor) {
        System.out.println(Menu.LINEA);
        System.out.println("✏️ MODIFICAR INFORMACIÓN PERSONAL");
        System.out.println(Menu.LINEA);

        System.out.printf("Nombre actual: %s%nIngrese nuevo nombre: ", profesor.getNombre());
        String nombre = scanner.nextLine();
        if (!nombre.isBlank()) profesor.setNombre(nombre);

        System.out.printf("Apellido actual: %s%nIngrese nuevo apellido: ", profesor.getApellido());
        String apellido = scanner.nextLine();
        if (!apellido.isBlank()) profesor.setApellido(apellido);

        System.out.println("✅ Información personal actualizada correctamente.");
        System.out.println(Menu.LINEA);
    }
}
