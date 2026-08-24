package Package;

public class Estudiante_SB extends Persona_SB {
    private String matricula;

    public Estudiante_SB(String nombre, String dni, String matricula) {
        super(nombre, dni);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + ", DNI: " + dni + ", Matrícula: " + matricula);
    }
}
	