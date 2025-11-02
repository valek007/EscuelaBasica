package principal.vista.presentaciones;

import java.util.Scanner;

import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Director;
import principal.vista.componentes.Menu;
import principal.vista.componentes.director.Informes;
import principal.vista.componentes.director.OpcionesDirector;

public class DirectorView {

	private OpcionesDirector opciones = new OpcionesDirector();
	private Director director; // el director actual
	private Scanner scanner;
	private Escuela escuela;
	
	

	public DirectorView(Director director, Scanner scanner, Escuela escuela) {
		this.director = director;
		this.scanner = scanner;
		this.escuela = escuela;
	}

	public void gestionMenuDirector() {
		int opc = -1;

		while (opc != 5) {
			System.out.println(Menu.LINEA);
			Menu.mostrarMenuDirector();

			if (!scanner.hasNextInt()) {
				System.out.println("⚠️ Entrada inválida. Ingrese un número.");
				scanner.nextLine();
				continue;
			}

			opc = scanner.nextInt();
			scanner.nextLine();

			switch (opc) {
			case 1 -> mostrarDatosEscuela();
			case 2 -> crearOModificarEscuela();
			case 3 -> modificarDatosDirector();
			case 4 -> generarInformes();
			case 5 -> {
				System.out.println("👋 Cerrando sesión del Director...");
				break;
			}
			default -> System.out.println("⚠️ Opción no válida. Intente nuevamente.");
			}
		}
	}

	private void mostrarDatosEscuela() {
		opciones.mostrarDatosEscuela(escuela);

	}

	private void crearOModificarEscuela() {
		opciones.crearOModificarEscuela(scanner, escuela);

	}

	private void modificarDatosDirector() {
		opciones.modificarDatosDirector(scanner, director);
	}

	private void generarInformes() {
		Informes informes = new Informes(escuela, scanner);
		informes.generarInformes();
	}
}
