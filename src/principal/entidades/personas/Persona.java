package principal.entidades.personas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter @Setter
@ToString
@SuperBuilder
public abstract class Persona implements Autenticable {

    private int id;
    private String usuario;
    private String password;
    private String nombre;
    private String apellido;
    private int edad;

    public Persona(int id, String nombre, String apellido, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.usuario = generarUsuario(nombre, edad);
        this.password = generarPassword(apellido, id);
    }

    private String generarUsuario(String nombre, int edad) {
        return nombre.toLowerCase().replaceAll("\\s+", "") + edad;
    }

    private String generarPassword(String apellido, int id) {
        return apellido.toLowerCase().replaceAll("\\s+", "") + id;
    }

    public void modificarCredenciales(String nuevoUsuario, String nuevaPassword) {
        this.usuario = nuevoUsuario;
        this.password = nuevaPassword;
    }
    
    public boolean verificarCredenciales(String usuario, String password) {
		return this.usuario.equals(usuario) && this.password.equals(password);
	}
}
