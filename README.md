# Escuela Básica

## Descripción general
Este proyecto simula la gestión de una escuela básica, incluyendo alumnos, profesores, clases y calificaciones. Está diseñado con un enfoque de modelo de negocio, utilizando el patrón MVC (Modelo-Vista-Controlador) para separar la lógica de la aplicación, la gestión de datos y la interfaz de usuario.

El objetivo principal es practicar y demostrar buenas prácticas en programación Java, incluyendo el manejo de colecciones, streams, genéricos y estructuras de datos, así como la interacción con objetos complejos y relaciones entre entidades (Alumno, Profesor, Clase, Director, Asignatura, Calificación).

## Funcionalidades
- Gestión de usuarios: alumnos, profesores y director.
- Distribución de alumnos en clases por grado y sección.
- Registro de calificaciones y cálculo de promedios.
- Visualización de informes:
  - Informe general de la escuela.
  - Lista de alumnos por grado y sección.
  - Notas por alumno.
  - Profesores y sus clases asignadas.
- Menús interactivos en consola para cada tipo de usuario.

## Tecnologías y herramientas utilizadas
- Java 17 (o superior) como lenguaje principal.
- Lombok para simplificar la creación de getters, setters y constructores.
- Colecciones de Java (List, Map, etc.) para gestionar alumnos, profesores y clases.
- Streams y lambdas para filtrar, ordenar y procesar datos de manera funcional.
- Genéricos para crear estructuras de datos reutilizables y seguras.
- MVC (Modelo-Vista-Controlador) para mantener la lógica de negocio separada de la interfaz.
- Eclipse IDE como entorno de desarrollo.
- Git y GitHub para control de versiones y gestión del proyecto.

## Estructura del proyecto
- **Modelo:** clases que representan entidades de la escuela (Alumno, Profesor, Clase, Calificacion, Director, Asignatura).
- **Vista:** menús interactivos en consola para cada tipo de usuario.
- **Controlador / Servicios:** clases que implementan la lógica de negocio, generación de datos, asignación de alumnos a clases y cálculo de calificaciones.
- **Informes:** generación de reportes formateados, tablas y estadísticas.

## Objetivos de aprendizaje
- Aplicar el patrón MVC en un proyecto real.
- Manipular colecciones y streams para filtrar, ordenar y procesar datos.
- Practicar el uso de genéricos y tipos parametrizados.
- Gestionar un proyecto completo en Eclipse con integración a Git/GitHub.
- Crear informes en consola con formato claro y legible, incluyendo tablas y estadísticas.
