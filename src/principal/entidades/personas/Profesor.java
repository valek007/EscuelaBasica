package principal.entidades.personas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString(callSuper = true)
@SuperBuilder
public class Profesor extends Persona {
	private String especialidad;

	public Profesor(int id, String nombre, String apellido, int edad, String especialidad) {
		super(id, nombre, apellido, edad);
		this.especialidad = especialidad;
	}
}
