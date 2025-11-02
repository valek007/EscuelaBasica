package principal.vista.componentes.director;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import principal.entidades.espacios.Clase;
import principal.entidades.espacios.Escuela;
import principal.entidades.evaluaciones.Calificacion;
import principal.entidades.personas.Alumno;
import principal.entidades.personas.Profesor;
import principal.vista.componentes.Menu;

public class Informes {

    private Escuela escuela;
    private Scanner scanner;

    public Informes(Escuela escuela, Scanner scanner) {
        this.escuela = escuela;
        this.scanner = scanner;
    }

    public void generarInformes() {
        int opcion = -1;

        while (opcion != 5) {
            System.out.println(Menu.LINEA);
            Menu.mostrarMenuInformes();

            if (!scanner.hasNextInt()) {
                System.out.println("⚠️ Entrada inválida. Ingrese un número.");
                scanner.nextLine();
                continue;
            }

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> generarInformeEscuela();
                case 2 -> generarInformeAlumnos();
                case 3 -> generarInformeNotasPorAlumno();
                case 4 -> generarInformeProfesores();
                case 5 -> System.out.println("👋 Volviendo al menú principal...");
                default -> System.out.println("⚠️ Opción no válida. Intente nuevamente.");
            }
        }
    }

    protected void generarInformeEscuela() {
        System.out.println(Menu.LINEA);
        System.out.println("🏫 INFORME GENERAL DE LA ESCUELA");
        System.out.println(Menu.LINEA);

        int totalAlumnos = escuela.getAlumnos().size();
        int totalProfesores = escuela.getProfesores().size();
        int totalClases = escuela.getClases().size();
        int capacidadMaxima = escuela.getCapacidadMaxima();

        List<Calificacion> calificaciones = escuela.getCalificaciones();
        double promedioGeneral = calificaciones.stream()
                .mapToDouble(Calificacion::getNota)
                .average()
                .orElse(0.0);

        System.out.println("---------------------------------------------");
        System.out.printf("| %-25s | %-15s |%n", "Concepto", "Valor");
        System.out.println("---------------------------------------------");
        System.out.printf("| %-25s | %-15s |%n", "Director", escuela.getDirector().getNombre() + " " + escuela.getDirector().getApellido());
        System.out.printf("| %-25s | %-15d |%n", "Total de alumnos", totalAlumnos);
        System.out.printf("| %-25s | %-15d |%n", "Total de profesores", totalProfesores);
        System.out.printf("| %-25s | %-15d |%n", "Total de clases", totalClases);
        System.out.printf("| %-25s | %-15.2f |%n", "Promedio general", promedioGeneral);
        System.out.printf("| %-25s | %-15d |%n", "Capacidad máxima", capacidadMaxima);
        System.out.printf("| %-25s | %-15d |%n", "Ocupación actual", totalAlumnos + totalProfesores + 1);
        System.out.println("---------------------------------------------");
        System.out.println(Menu.LINEA);
    }

    private void generarInformeAlumnos() {
        System.out.println(Menu.LINEA);
        System.out.println("👩‍🎓 INFORME DE ALUMNOS POR GRADO Y SECCIÓN");
        System.out.println(Menu.LINEA);

        escuela.getClases().stream()
                .sorted(Comparator.comparingInt(Clase::getGrado).thenComparing(Clase::getSeccion))
                .forEach(clase -> {
                    System.out.printf("Grado %d, Sección %c%n", clase.getGrado(), clase.getSeccion());
                    if (clase.getAlumnos().isEmpty()) {
                        System.out.println("  (Sin alumnos)");
                    } else {
                        System.out.println("---------------------------------------------------------------");
                        System.out.printf("| %-4s | %-15s | %-15s | %-4s | %-7s |%n", "ID", "Nombre", "Apellido", "Edad", "Promedio");
                        System.out.println("---------------------------------------------------------------");
                        for (Alumno a : clase.getAlumnos()) {
                            double promedio = escuela.getCalificaciones().stream()
                                    .filter(c -> c.getAlumno().equals(a))
                                    .mapToDouble(Calificacion::getNota)
                                    .average()
                                    .orElse(0.0);
                            System.out.printf("| %-4d | %-15s | %-15s | %-4d | %-7.2f |%n",
                                    a.getId(), a.getNombre(), a.getApellido(), a.getEdad(), promedio);
                        }
                        System.out.println("-------------------------------------------------------------");
                    }
                    System.out.println();
                });
    }

    private void generarInformeNotasPorAlumno() {
        System.out.println(Menu.LINEA);
        System.out.println("📘 INFORME DE CALIFICACIONES POR ALUMNO");
        System.out.println(Menu.LINEA);

        for (Alumno a : escuela.getAlumnos()) {
            System.out.printf("Alumno: %s %s (Grado %d%c)%n", a.getNombre(), a.getApellido(), a.getGrado(), a.getSeccion());
            List<Calificacion> califs = escuela.getCalificaciones().stream()
                    .filter(c -> c.getAlumno().equals(a))
                    .toList();
            if (califs.isEmpty()) {
                System.out.println("  (Sin calificaciones registradas)");
            } else {
                System.out.println("---------------------------------");
                System.out.printf("| %-20s | %-5s |%n", "Asignatura", "Nota");
                System.out.println("---------------------------------");
                for (Calificacion c : califs) {
                    System.out.printf("| %-20s | %-5.1f |%n", c.getAsignatura().getNombre(), c.getNota());
                }
                System.out.println("---------------------------------");
            }
            System.out.println(Menu.LINEA);
        }
    }

    private void generarInformeProfesores() {
        System.out.println(Menu.LINEA);
        System.out.println("👨‍🏫 INFORME DE PROFESORES Y CLASES ASIGNADAS");
        System.out.println(Menu.LINEA);

        for (Profesor prof : escuela.getProfesores()) {
            System.out.printf("Profesor: %s %s%n", prof.getNombre(), prof.getApellido());
            List<Clase> clasesProfesor = escuela.getClases().stream()
                    .filter(c -> c.getProfesores().contains(prof))
                    .toList();

            if (clasesProfesor.isEmpty()) {
                System.out.println("  (No tiene clases asignadas)");
            } else {
                System.out.println("-------------------------------------------");
                System.out.printf("| %-10s | %-7s | %-10s |%n", "Grado", "Sección", "Alumnos");
                System.out.println("-------------------------------------------");
                for (Clase clase : clasesProfesor) {
                    System.out.printf("| %-10d | %-7c | %-10d |%n",
                            clase.getGrado(), clase.getSeccion(), clase.getAlumnos().size());
                }
                System.out.println("-------------------------------------------");
            }
            System.out.println(Menu.LINEA);
        }
    }
}
