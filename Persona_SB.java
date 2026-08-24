package Package;

public abstract class Persona_SB {
    protected String nombre;
    protected String dni;
    public Persona_SB(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDni() {
        return dni;
    }
    public abstract void mostrarInfo();
}
