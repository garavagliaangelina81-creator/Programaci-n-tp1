import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre; 
    private List<miembroUniversidad> miembros;

    // Constructor
    public Universidad(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    // Getter del nombre
    public String getNombre() {
        return nombre;
    }

    // Método para agregar un miembro
    public void agregarMiembro(miembroUniversidad miembro) {
        miembros.add(miembro);
    }

    // Listar todos los miembros
    public void listarMiembros() {
        System.out.println("Miembros de la universidad " + nombre + ":");
        for (miembroUniversidad m : miembros) {
            Persona p = (Persona) m; // Convertimos a Persona para obtener nombre y apellido
            System.out.println("- " + m.obtenerRol() + ": " + p.getNombre() + " " + p.getApellido());
        }
    }

    // Buscar miembros por el rol
    public List<miembroUniversidad> buscarPorRol(String rol) {
        List<miembroUniversidad> resultado = new ArrayList<>();
        for (miembroUniversidad m : miembros) {
            if (m.obtenerRol().equalsIgnoreCase(rol)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    // Mostrar información completa de todos los miembros
    public void mostrarInformacionCompleta() {
        System.out.println("Información completa de los miembros de " + nombre + ":");
        for (miembroUniversidad m : miembros) {
            System.out.println("\n--------------------------");
            System.out.println(m.obtenerInformacionCompleta());
        }
    }


    // MÉTODO RECURSIVO: Contar estudiantes por carrera
    
    public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {
        if (estudiantes == null || indice >= estudiantes.length) {
            return 0;
        }
        int contador = estudiantes[indice].getCarrera().equalsIgnoreCase(carrera) ? 1 : 0;
        return contador + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1);
    }

    
    //  MÉTODO ITERATIVO: Contar estudiantes por carrera
    
    public static int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
        if (estudiantes == null) return 0;
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.getCarrera().equalsIgnoreCase(carrera)) {
                contador++;
            }
        }
        return contador;
    }

    public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {
    // Caso base: fin del arreglo o lista vacía
    if (estudiantes == null || indice >= estudiantes.length) {
        return null;
    }

    // Caso base: encontrado
    if (estudiantes[indice].getDocumento().equalsIgnoreCase(documento)) {
        return estudiantes[indice];
    }

    // Llamada recursiva
    return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);
}
public static Estudiante buscarEstudianteIterativo(Estudiante[] estudiantes, String documento) {
    if (estudiantes == null) return null;

    for (Estudiante e : estudiantes) {
        if (e.getDocumento().equalsIgnoreCase(documento)) {
            return e;
        }
    }
    return null;
}

}




