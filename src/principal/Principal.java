package principal;

import principal.servicio.espacios.EscuelaService;
import principal.vista.Presentacion;

public class Principal {
	
	public static void main(String[] args) {
		EscuelaService servicio = new EscuelaService();
        Presentacion app = new Presentacion(servicio);
        app.iniciarSistema();
	}

}
