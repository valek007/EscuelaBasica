package principal.servicio.seguridad;

import java.util.List;
import java.util.Scanner;

import principal.entidades.personas.Persona;

public class LoginManager {

    private static final int MAX_INTENTOS = 3;

    /**
     * Login genérico para cualquier lista de personas (Profesores o Alumnos)
     */
    public static <T extends Persona> T loginPersona(Scanner scanner, List<T> listaPersonas) {
        int intentos = 0;
        T persona = null;

        while (persona == null && intentos < MAX_INTENTOS) {
            System.out.print("Ingrese su usuario: ");
            String usuario = scanner.nextLine();
            System.out.print("Ingrese su contraseña: ");
            String password = scanner.nextLine();

            for (T p : listaPersonas) {
            	if (p.getUsuario() != null && p.getUsuario().equals(usuario) &&
            		    p.getPassword() != null && p.getPassword().equals(password)) {
            		    persona = p;
            		    System.out.println("✅ Autenticación exitosa. Bienvenido, " + p.getNombre() + "!");
            		    break;
            		}
            }

            if (persona == null) {
                intentos++;
                System.out.println("❌ Usuario o contraseña incorrectos. Intento " + intentos + " de " + MAX_INTENTOS);
            }
        }

        if (persona == null) {
            System.out.println("⚠️ Ha excedido el número máximo de intentos. Vuelva a intentarlo más tarde.");
        }

        return persona;
    }
}
