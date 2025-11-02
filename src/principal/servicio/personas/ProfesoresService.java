package principal.servicio.personas;

import java.util.ArrayList;
import java.util.List;

import principal.entidades.personas.Profesor;

public class ProfesoresService {

    public static List<Profesor> generarProfesores() {
        List<Profesor> profesoresPorDefecto = new ArrayList<>();

        profesoresPorDefecto.add(Profesor.builder().id(1).nombre("Juan").apellido("Pérez").edad(40).especialidad("Matemáticas")
                .usuario("juan40").password("perez1").build());
        profesoresPorDefecto.add(Profesor.builder().id(2).nombre("María").apellido("García").edad(35).especialidad("Lengua")
                .usuario("maria35").password("garcia2").build());
        profesoresPorDefecto.add(Profesor.builder().id(3).nombre("Carlos").apellido("López").edad(45).especialidad("Física")
                .usuario("carlos45").password("lopez3").build());
        profesoresPorDefecto.add(Profesor.builder().id(4).nombre("Laura").apellido("Martínez").edad(38).especialidad("Química")
                .usuario("laura38").password("martinez4").build());
        profesoresPorDefecto.add(Profesor.builder().id(5).nombre("Pedro").apellido("Sánchez").edad(50).especialidad("Historia")
                .usuario("pedro50").password("sanchez5").build());
        profesoresPorDefecto.add(Profesor.builder().id(6).nombre("Ana").apellido("Ramírez").edad(32).especialidad("Biología")
                .usuario("ana32").password("ramirez6").build());
        profesoresPorDefecto.add(Profesor.builder().id(7).nombre("Jorge").apellido("Torres").edad(42).especialidad("Geografía")
                .usuario("jorge42").password("torres7").build());
        profesoresPorDefecto.add(Profesor.builder().id(8).nombre("Lucía").apellido("Flores").edad(36).especialidad("Arte")
                .usuario("lucia36").password("flores8").build());
        profesoresPorDefecto.add(Profesor.builder().id(9).nombre("Miguel").apellido("Vargas").edad(39).especialidad("Educación Física")
                .usuario("miguel39").password("vargas9").build());
        profesoresPorDefecto.add(Profesor.builder().id(10).nombre("Sofía").apellido("Gómez").edad(41).especialidad("Música")
                .usuario("sofia41").password("gomez10").build());

        return profesoresPorDefecto;
    }

}

