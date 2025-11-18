import java.util.List;

public class Estudiante extends Persona implements miembroUniversidad {
    // Atributos específicos de Estudiante
    private String carrera;
    private double promedio;
    private List<Materia> materias;

    // Constructor
    public Estudiante(String nombre, String apellido, int edad, String documento,
                      String carrera, double promedio, List<Materia> materias) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.promedio = promedio;
        this.materias = materias;
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

    public List<Materia> getMaterias() { return materias; }
    public void setMaterias(List<Materia> materias) { this.materias = materias; }

    // Implementación de la interfaz
    @Override
    public String obtenerRol() {
        return "Estudiante";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return "Rol: Estudiante\n" +
                "Nombre: " + getNombre() + " " + getApellido() + "\n" +
                "Edad: " + getEdad() + "\n" +
                "Documento: " + getDocumento() + "\n" +
                "Carrera: " + carrera + "\n" +
                "Promedio: " + promedio + "\n" +
                "Materias: " + materias;
    }

    // toString para incluir los datos de Persona y Estudiante
    @Override
    public String toString() {
        return super.toString() + " | Estudiante {" +
                "carrera='" + carrera + '\'' +
                ", promedio=" + promedio +
                ", materias=" + materias +
                '}';
    }

    // =========================================================
    // 💡 MÉTODO RECURSIVO para calcular el promedio académico
    // =========================================================
    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (materias == null || materias.length == 0) return 0.0;
        if (indice == materias.length - 1) {
            return materias[indice].getNota();
        }
        return materias[indice].getNota() + calcularPromedioRecursivo(materias, indice + 1);
    }

    // Método auxiliar para calcular el promedio final
    public double obtenerPromedioRecursivo() {
        if (materias == null || materias.isEmpty()) return 0.0;
        Materia[] arrayMaterias = materias.toArray(new Materia[0]);
        double suma = calcularPromedioRecursivo(arrayMaterias, 0);
        return suma / materias.size();
    }

    // =========================================================
    // 🧮 MÉTODO ITERATIVO para calcular el promedio académico
    // =========================================================
    public double calcularPromedioIterativo() {
        if (materias == null || materias.isEmpty()) return 0.0;
        double suma = 0;
        for (Materia m : materias) {
            suma += m.getNota();
        }
        return suma / materias.size();
    }
}
