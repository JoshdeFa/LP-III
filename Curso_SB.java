package Package;
import java.util.ArrayList;
import java.util.List;
public class Curso_SB {
    private String nombre;
    private String categoria;
    private Profesor_SB profesor;
    private List<Estudiante_SB> estudiantes;
    public Curso_SB(String nombre, String categoria) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.estudiantes = new ArrayList<>();
    }
    public String getNombre() {
        return nombre;
    }
    public String getCategoria() {
        return categoria;
    }
    public void asignarProfesor(Profesor_SB profesor) {
        this.profesor = profesor;
    }
    public void inscribirEstudiante(Estudiante_SB estudiante) {
        estudiantes.add(estudiante);
    }
    public void mostrarInfo() {
        System.out.println("Curso: " + nombre + ", Categoría: " + categoria);
        if (profesor != null) {
            System.out.print("Profesor asignado: ");
            profesor.mostrarInfo();
        }
        System.out.println("Estudiantes inscritos:");
        for (Estudiante_SB e : estudiantes) {
            e.mostrarInfo();
        }
    }
}
