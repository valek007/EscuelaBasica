package principal.vista.componentes.director;

import java.util.Scanner;

import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Director;
import principal.vista.componentes.Menu;

public class OpcionesDirector {

	public void mostrarDatosEscuela(Escuela escuela) {
        System.out.println(Menu.LINEA);
        System.out.println("🏫 DATOS ACTUALES DE LA ESCUELA");
        System.out.println(Menu.LINEA);
        System.out.printf("| %-20s : %-30s |%n", "Nombre", escuela.getNombreEscuela());
        System.out.printf("| %-20s : %-30d |%n", "Capacidad máxima", escuela.getCapacidadMaxima());
        System.out.printf("| %-20s : %-30d |%n", "Número de profesores", escuela.obtenerNumeroProfesores());
        System.out.printf("| %-20s : %-30d |%n", "Número de alumnos", escuela.obtenerNumeroAlumnos());
        System.out.println(Menu.LINEA);
    }

	public void crearOModificarEscuela(Scanner scanner, Escuela escuela) {
		System.out.println("Ingrese los datos de la escuela separados por comas en este orden:");
		System.out.println("Nombre, Capacidad máxima");
		System.out.println("Ejemplo: Colegio Sol, 120");

		String linea = scanner.nextLine();
		String[] partes = linea.split(",");

		if (partes.length != 2) {
			System.out.println("⚠️ Entrada inválida. Debe ingresar 2 valores separados por coma.");
			return;
		}

		try {
			String nombre = partes[0].trim();
			int capacidad = Integer.parseInt(partes[1].trim());

			escuela.setNombreEscuela(nombre);
			escuela.setCapacidadMaxima(capacidad);

			System.out.println("✅ Escuela creada/modificada correctamente: " + nombre);
		} catch (NumberFormatException e) {
			System.out.println("⚠️ Entrada inválida. Asegúrate de que el número de capacidad sea válido.");
		}
	}

	public void modificarDatosDirector(Scanner scanner, Director director) {
		System.out.println(Menu.LINEA);

		System.out.print("Ingrese nuevo nombre (actual: " + director.getNombre() + "): ");
		director.setNombre(scanner.nextLine());

		System.out.print("Ingrese nuevo apellido (actual: " + director.getApellido() + "): ");
		director.setApellido(scanner.nextLine());

		System.out.print("Ingrese nueva edad (actual: " + director.getEdad() + "): ");
		director.setEdad(scanner.nextInt());
		scanner.nextLine();

		// Aquí podrías agregar más campos si es necesario como departamento, etc.

		System.out.println("✅ Datos del profesor actualizados correctamente.");
	}

}
