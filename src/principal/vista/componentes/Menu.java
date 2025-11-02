package principal.vista.componentes;

public class Menu {

	public static final String LINEA = "══════════════════════════════════════════════════════════════";

	public static void mostrarMenuIdentificador() {
		System.out.println("""
				╔══════════════════════════════════════════════╗
				║        🎓  SISTEMA DE GESTIÓN ESCOLAR         ║
				╚══════════════════════════════════════════════╝

				[1] 👑 Director
				[2] 👨‍🏫 Profesor
				[3] 👩‍🎓 Alumno
				[4] 🚪 Salir

				➤ Seleccione una opción:
				""");
	}

	public static void mostrarMenuDirector() {
		System.out.println("""
                ╔══════════════════════════════════════════════╗
                ║              👑 MENÚ DEL DIRECTOR             ║
                ╚══════════════════════════════════════════════╝
                
                [1] 🏫 Ver datos de la escuela
                [2] ✏️ Crear/Modificar escuela
                [3] 👨‍🏫 Modificar datos de un profesor
                [4] 📊 Generar informes
                [5] 🚪 Cerrar sesión
                
                ➤ Seleccione una opción:
                """);
	}

	public static void mostrarMenuConfiguracionEscuela() {
		System.out.println("""
				╔══════════════════════════════════════════════╗
				║         🏫 MENÚ DE CONFIGURACIÓN ESCUELA      ║
				╚══════════════════════════════════════════════╝

				[1] ✏️ Modificar Nombre de la Escuela
				[2] 🏢 Modificar Capacidad Máxima
				[3] 👨‍🏫 Modificar Número de Profesores
				[4] 👩‍🎓 Modificar Número de Alumnos
				[5] 🚪 Volver al Menú Anterior
					""");
	}

	public static void mostrarMenuProfesor() {
		System.out.println("""
                ╔══════════════════════════════════════════════╗
                ║               👨‍🏫 MENÚ DEL PROFESOR          ║
                ╚══════════════════════════════════════════════╝
                
                [1] 📘 Ver clases asignadas
                [2] 👩‍🎓 Ver alumnos de mis clases
                [3] ✏️ Modificar información personal
                [4] 🚪 Cerrar sesión
                
                ➤ Seleccione una opción:
                """);
	}

	public static void mostrarMenuAlumno() {
	    System.out.println("""
	            ╔══════════════════════════════════════════════╗
	            ║               👩‍🎓 MENÚ DEL ALUMNO          ║
	            ╚══════════════════════════════════════════════╝

	            [1] 🧾 Ver Calificaciones
	            [2] 👥 Ver Compañeros de Clase
	            [3] 🚪 Cerrar Sesión

	            ➤ Seleccione una opción:
	            """);
	}
	
	public static void mostrarMenuInformes() {
		System.out.println("""
                📊 MENÚ DE INFORMES
                ══════════════════════════════════════════════
                [1] 🏫 Informe general de la escuela
                [2] 👩‍🎓 Informe de alumnos (por grado y sección)
                [3] 📘 Informe de calificaciones por alumno
                [4] 👨‍🏫 Informe de profesores y clases asignadas
                [5] 🚪 Volver al menú principal
                ➤ Seleccione una opción:
                """);
	}
}
