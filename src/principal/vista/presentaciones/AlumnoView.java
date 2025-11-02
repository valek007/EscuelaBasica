package principal.vista.presentaciones;

import java.util.Scanner;

import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Alumno;
import principal.vista.componentes.Menu;
import principal.vista.componentes.alumno.OpcionesAlumno;

public class AlumnoView {
	
	private OpcionesAlumno opciones = new OpcionesAlumno();
	private Alumno alumno; // el alumno actual
	private Scanner scanner;
	private Escuela escuela;
	
	
	public AlumnoView(Alumno alumno, Scanner scanner, Escuela escuela) {
		this.alumno = alumno;
		this.scanner = scanner;
		this.escuela = escuela;
	}

    public void gestionMenuAlumno() {
        int opc = -1;
        
        while (opc != 3) {
        	System.out.println(Menu.LINEA);
        	 Menu.mostrarMenuAlumno();
        	 
            if (!scanner.hasNextInt()) {
                System.out.println("⚠️ Entrada inválida. Ingrese un número.");
                scanner.nextLine();
                continue;
            }

            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc) {
                case 1 -> verCalificaciones();
                case 2 -> verCompañerosClase();
                case 3 -> {System.out.println("👋 Cerrando sesión del Alumno..."); break;}
                default -> System.out.println("⚠️ Opción no válida. Intente nuevamente.");
            }
        }
    }

    private void verCalificaciones() {
        opciones.verCalificaciones(alumno, escuela);
    }
    
    private void verCompañerosClase() {
        opciones.verCompañerosClase(alumno, escuela);
    }

}
