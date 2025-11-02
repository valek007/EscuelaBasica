package principal.vista;

import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

import principal.entidades.espacios.Escuela;
import principal.entidades.personas.Persona;
import principal.servicio.espacios.EscuelaService;
import principal.servicio.seguridad.LoginManager;
import principal.vista.componentes.Menu;
import principal.vista.presentaciones.AlumnoView;
import principal.vista.presentaciones.DirectorView;
import principal.vista.presentaciones.ProfesorView;

public class Presentacion {

    private final Escuela escuela;

    public Presentacion(EscuelaService escuelaService) {
        this.escuela = escuelaService.getEscuela();
    }

	public void iniciarSistema() {
		try (Scanner scanner = new Scanner(System.in)) {
			int opc = -1;

			while (opc != 4) {
				// Mostrar menú principal
				Menu.mostrarMenuIdentificador();

				System.out.println(Menu.LINEA);
				if (!scanner.hasNextInt()) {
					System.out.println("⚠️ Entrada inválida. Ingrese un número.");
					scanner.nextLine();
					continue;
				}

				opc = scanner.nextInt();
				scanner.nextLine(); // limpia el buffer

				switch (opc) {
				case 1 -> manejarLoginYVista(scanner, List.of(escuela.getDirector()),
						d -> () -> new DirectorView(d, scanner, escuela).gestionMenuDirector());
				case 2 -> manejarLoginYVista(scanner, escuela.getProfesores(),
						p -> () -> new ProfesorView(p, scanner, escuela).gestionMenuProfesor());
				case 3 -> manejarLoginYVista(scanner, escuela.getAlumnos(),
						a -> () -> new AlumnoView(a, scanner, escuela).gestionMenuAlumno());
				case 4 -> System.out.println("👋 Saliendo del sistema...");
				default -> System.out.println("⚠️ Opción no válida. Intente nuevamente.");
				}
			}

		} catch (Exception e) {
			System.out.println("❌ Ocurrió un error inesperado: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private <T extends Persona> void manejarLoginYVista(Scanner scanner, List<T> lista,
			Function<T, Runnable> vistaBuilder) {
		T persona = LoginManager.loginPersona(scanner, lista);
		if (persona != null) {
			vistaBuilder.apply(persona).run();
		}
	}
}
