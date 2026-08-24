package Package;

import java.util.ArrayList;
import java.util.List;
public class SistemaGestion_SB {
    private List<Curso_SB> cursos;
    private List<Estudiante_SB> estudiantes;
    private List<Profesor_SB> profesores;
    public SistemaGestion_SB() {
        cursos = new ArrayList<>();
        estudiantes = new ArrayList<>();
        profesores = new ArrayList<>();
    }
    public void agregarCurso(Curso_SB curso) {
        cursos.add(curso);
    }
    public void agregarEstudiante(Estudiante_SB estudiante) {
        estudiantes.add(estudiante);
    }
    public void agregarProfesor(Profesor_SB profesor) {
        profesores.add(profesor);
    }
    public void inscribirEstudianteEnCurso(Estudiante_SB estudiante, Curso_SB curso) {
        curso.inscribirEstudiante(estudiante);
    }
    public void asignarProfesorACurso(Profesor_SB profesor, Curso_SB curso) {
        curso.asignarProfesor(profesor);
    }
    public void mostrarCursos() {
        for (Curso_SB curso : cursos) {
            curso.mostrarInfo();
            System.out.println();
        }
    }
}
