package Package;

public class Profesor_SB extends Persona_SB {
    private String especialidad;

    public Profesor_SB(String nombre, String dni, String especialidad) {
        super(nombre, dni);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Profesor: " + nombre + ", DNI: " + dni + ", Especialidad: " + especialidad);
    }
}
