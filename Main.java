
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        CursoGrabado grabado = new CursoGrabado(
                "Java desde cero",
                40,
                50000,
                "Udemy",
                "31/12/2026"
        );

        MentoriaEnVivo mentoria = new MentoriaEnVivo(
                "Programacion avanzada",
                20,
                80000,
                "https://meet.google.com/ejemplo",
                2
        );

        TallerPresencial taller = new TallerPresencial(
                "Desarrollo Web",
                16,
                60000,
                5,
                "Av. San Martin 1200, Mendoza",
                2
        );

        // Lista general de cursos
        ArrayList<Curso> cursos = new ArrayList<>();

        cursos.add(grabado);
        cursos.add(mentoria);
        cursos.add(taller);

        // Inscripciones
        System.out.println("===== INSCRIPCIONES =====");

        System.out.println("\nCurso grabado:");
        grabado.inscribirAlumno("Gabriel");

        System.out.println("\nMentoria en vivo:");
        mentoria.inscribirAlumno("Carlos");
        mentoria.inscribirAlumno("Lucia");
        mentoria.inscribirAlumno("Martin");

        System.out.println("\nTaller presencial:");
        taller.inscribirAlumno("Pedro");
        taller.inscribirAlumno("Sofia");

        // Mostrar oferta academica
        System.out.println("\n===== OFERTA ACADEMICA =====");

        for (Curso curso : cursos) {
            curso.mostrarInformacion();
        }

        // Resumen de precios
        System.out.println("\n===== RESUMEN DE PRECIOS =====");

        for (Curso curso : cursos) {
            System.out.println(curso.nombreCurso +
                    ": $" + curso.calcularPrecioFinal());
        }
    }
}
