package principal.entidades.evaluaciones;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter @Setter
@ToString
public class Asignatura {

	private String nombre;
	private int horasSemanales;
}
