package Package;

public class Principal_SB {
    public static void main(String[] args) {
        SistemaGestion_SB sistema = new SistemaGestion_SB();

        Estudiante_SB estudiante1 = new Estudiante_SB("Juan Pérez", "12345678", "MAT2026");
        Estudiante_SB estudiante2 = new Estudiante_SB("María López", "87654321", "PRO2026");
        Profesor_SB profesor1 = new Profesor_SB("Carlos García", "23456789", "Matemáticas");
        Profesor_SB profesor2 = new Profesor_SB("Ana Torres", "98765432", "Programación");
        Curso_SB curso1 = new Curso_SB("Cálculo I", "Matemáticas");
        Curso_SB curso2 = new Curso_SB("Java Básico", "Programación");

        sistema.agregarEstudiante(estudiante1);
        sistema.agregarEstudiante(estudiante2);
        sistema.agregarProfesor(profesor1);
        sistema.agregarProfesor(profesor2);

        sistema.agregarCurso(curso1);
        sistema.agregarCurso(curso2);

        sistema.asignarProfesorACurso(profesor1, curso1);
        sistema.asignarProfesorACurso(profesor2, curso2);

        sistema.inscribirEstudianteEnCurso(estudiante1, curso1);
        sistema.inscribirEstudianteEnCurso(estudiante2, curso2);
        sistema.mostrarCursos();
    }
}
