package principal.entidades.personas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
public class Director extends Persona {
	
	// Aquí se pueden agregar atributos específicos del Director si es necesario

	public Director(int id, String nombre, String apellido, int edad) {
		super(id, nombre, apellido, edad);
	}

}
