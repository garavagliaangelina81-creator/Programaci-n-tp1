import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {

        // Crear la universidad
        Universidad universidad = new Universidad("Universidad Nacional de Villa Mercedes");

        // Crear estudiante, profesor y personal
        Estudiante estudiante1 = new Estudiante("Angelina", "Garavaglia", 21, 222222, "Programacion", 9.9, List.of("pdp", "programacion"));
        Profesor profesor1 = new Profesor(
                "Walter", "Pérez", 30, "67890",
                "Informática", 15);

        Personal personal1 = new Personal(
                "Laura", "Gómez", 38, "54321",
                "Finanzas", "Contadora",
                LocalDate.of(2020, 3, 15));

        // Agregar los miembros a la universidad
        universidad.agregarMiembro(estudiante1);
        universidad.agregarMiembro(profesor1);
        universidad.agregarMiembro(personal1);

        // ======= POLIMORFISMO =======
        System.out.println("=== LISTA DE MIEMBROS DE LA UNIVERSIDAD ===");
        universidad.listarMiembros();

        System.out.println("\n=== INFORMACIÓN COMPLETA DE CADA MIEMBRO ===");
        universidad.mostrarInformacionCompleta();

        // Procesar a todos los miembros de forma genérica
        System.out.println("\n=== PROCESAMIENTO POLIMÓRFICO ===");
        for (miembroUniversidad miembro : universidad.buscarPorRol("Estudiante")) {
            System.out.println("Procesando: " + miembro.obtenerRol());
            System.out.println(miembro.obtenerInformacionCompleta());
        }

        // Comportamiento diferente según la clase concreta
        System.out.println("\n=== COMPARACIÓN DE COMPORTAMIENTO ===");
        for (miembroUniversidad miembro : List.of(estudiante1, profesor1, personal1)) {
            System.out.println("\n➡ Rol detectado: " + miembro.obtenerRol());
            System.out.println("Detalles:\n" + miembro.obtenerInformacionCompleta());
        }

        // ======= RECURSIVIDAD =======
        Estudiante[] estudiantes = {estudiante1};

        System.out.println("\nContar 'Programación' (Iterativo): " +
                Universidad.contarEstudiantesIterativo(estudiantes, "Programación"));
        System.out.println("Contar 'Programación' (Recursivo): " +
                Universidad.contarEstudiantesRecursivo(estudiantes, "Programación", 0));

        // Buscar estudiante por documento (recursivo)
        Estudiante encontradoRecursivo =
                Universidad.buscarEstudianteRecursivo(estudiantes, "222222", 0);
        System.out.println("\nResultado búsqueda recursiva:");
        System.out.println(encontradoRecursivo != null
                ? encontradoRecursivo.obtenerInformacionCompleta()
                : "No encontrado.");

        // ======= ORDENAMIENTO Y BÚSQUEDA BINARIA =======
        System.out.println("\n=== BÚSQUEDA BINARIA DE ESTUDIANTES ===");

        Estudiante[] estudiantesBinarios = {
                new Estudiante("Sofía", "Zalazar", 21, "111", "Derecho", 9.0, List.of("Derecho I")),
                new Estudiante("Lucas", "Martinez", 22, "222", "Medicina", 8.5, List.of("Anatomía")),
                new Estudiante("Ana", "Benítez", 20, "333", "Programación", 9.3, List.of("PDP"))
        };

        // Mostrar antes de ordenar
        System.out.println("\nAntes de ordenar:");
        for (Estudiante e : estudiantesBinarios) {
            System.out.println(e.getApellido() + ", " + e.getNombre());
        }

        // Ordenar por apellido
        Universidad.ordenarEstudiantesPorApellido(estudiantesBinarios);

        // Mostrar después de ordenar
        System.out.println("\nDespués de ordenar:");
        for (Estudiante e : estudiantesBinarios) {
            System.out.println(e.getApellido() + ", " + e.getNombre());
        }

        // Buscar usando búsqueda binaria
        String apellidoBuscado = "Benítez";
        int indiceEncontrado = Universidad.busquedaBinariaEstudiantes(estudiantesBinarios, apellidoBuscado);
        System.out.println("\nResultado búsqueda binaria para '" + apellidoBuscado + "':");
        if (indiceEncontrado != -1) {
            System.out.println("Encontrado en posición " + indiceEncontrado + ": "
                    + estudiantesBinarios[indiceEncontrado].getNombre() + " "
                    + estudiantesBinarios[indiceEncontrado].getApellido());
        } else {
            System.out.println("No se encontró el estudiante con apellido '" + apellidoBuscado + "'");
        }
    }
}
