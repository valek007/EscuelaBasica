package principal.vista.presentaciones;

import java.util.Scanner;

import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Profesor;
import principal.vista.componentes.Menu;
import principal.vista.componentes.profesor.OpcionesProfesor;

public class ProfesorView {

	private OpcionesProfesor opciones = new OpcionesProfesor();
	private Profesor profesor; // el profesor actual
	private Scanner scanner;
	private Escuela escuela;

	public ProfesorView(Profesor profesor, Scanner scanner, Escuela escuela) {
		this.profesor = profesor;
		this.scanner = scanner;
		this.escuela = escuela;
	}

	public void gestionMenuProfesor() {
		int opc = -1;

		while (opc != 4) {
			System.out.println(Menu.LINEA);
			Menu.mostrarMenuProfesor();

			if (!scanner.hasNextInt()) {
				System.out.println("⚠️ Entrada inválida. Ingrese un número.");
				scanner.nextLine();
				continue;
			}

			opc = scanner.nextInt();
			scanner.nextLine();

			switch (opc) {
			case 1 -> verClasesAsignadas();
			case 2 -> verAlumnosClases();
			case 3 -> modificarInformacionProfesor();
			case 4 -> System.out.println("👋 Cerrando sesión del Profesor...");
			default -> System.out.println("⚠️ Opción no válida. Intente nuevamente.");
			}
		}
	}

	private void verClasesAsignadas() {
		opciones.verClasesAsignadas(escuela, profesor);
	}

	private void verAlumnosClases() {
		opciones.verAlumnosClases(escuela, profesor);
	}

	private void modificarInformacionProfesor() {
		opciones.modificarInformacionProfesor(scanner, profesor);
	}
}
