package principal.entidades.personas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;


@Getter @Setter
@ToString(callSuper = true)
@SuperBuilder
public class Alumno extends Persona {
    private int grado;
    private char seccion;
    
    public Alumno(int id, String nombre, String apellido, int edad, int grado, char seccion) {
		super(id, nombre, apellido, edad);
		this.grado = grado;
		this.seccion = seccion;
	}
}