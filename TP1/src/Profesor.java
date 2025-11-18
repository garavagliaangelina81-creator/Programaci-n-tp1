import java.util.ArrayList;
import java.util.List;

public class Profesor extends Persona implements miembroUniversidad {
    // Atributos específicos de Profesor
    private String especialidad;
    private int añosExperiencia;
    private List<Materia> materiasAsignadas;

    // Constructor
    public Profesor(String nombre, String apellido, int edad, String documento,
                    String especialidad, int añosExperiencia) {
        // Llamada al constructor de la clase base Persona
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.materiasAsignadas = new ArrayList<>(); // lista vacía por defecto
    }

    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public int getAñosExperiencia() { return añosExperiencia; }
    public void setAñosExperiencia(int añosExperiencia) { this.añosExperiencia = añosExperiencia; }

    public List<Materia> getMateriasAsignadas() { return materiasAsignadas; }
    public void setMateriasAsignadas(List<Materia> materiasAsignadas) { this.materiasAsignadas = materiasAsignadas; }

    // Método para asignar una nueva materia al profesor
    public void asignarMateria(Materia materia) { this.materiasAsignadas.add(materia); }

    // Implementación de la interfaz
    @Override
    public String obtenerRol() {
        return "Profesor";
    }

    @Override
    public String obtenerInformacionCompleta() {
        return "Rol: Profesor\n" +
                "Nombre: " + getNombre() + " " + getApellido() + "\n" +
                "Edad: " + getEdad() + "\n" +
                "Documento: " + getDocumento() + "\n" +
                "Especialidad: " + especialidad + "\n" +
                "Años de experiencia: " + añosExperiencia + "\n" +
                "Materias asignadas: " + materiasAsignadas;
    }




    // Sobrescribir toString para incluir la información del profesor
    @Override
    public String toString() {
        return super.toString() + " | Profesor {" +
                "especialidad='" + especialidad + '\'' +
                ", añosExperiencia=" + añosExperiencia +
                ", materiasAsignadas=" + materiasAsignadas +
                '}';
    }
}
