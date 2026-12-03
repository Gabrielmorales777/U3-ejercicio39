
public class MentoriaEnVivo extends Curso {

    private String enlaceVideollamada;
    private int cupoMaximo;
    private int alumnosInscritos;

    public MentoriaEnVivo(String nombreCurso, int horasTotales,
                          double precioBase, String enlaceVideollamada,
                          int cupoMaximo) {

        super(nombreCurso, horasTotales, precioBase);
        this.enlaceVideollamada = enlaceVideollamada;
        this.cupoMaximo = cupoMaximo;
        this.alumnosInscritos = 0;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {

        if (enlaceVideollamada == null ||
                enlaceVideollamada.isBlank()) {
            System.out.println("Inscripcion rechazada: enlace de videollamada no disponible.");
            return false;
        }

        if (alumnosInscritos >= cupoMaximo) {
            System.out.println("Inscripcion rechazada: no quedan cupos disponibles.");
            return false;
        }

        alumnosInscritos++;

        System.out.println(nombreAlumno + " se inscribio correctamente en la mentoria.");
        System.out.println("Cupos ocupados: " + alumnosInscritos +
                "/" + cupoMaximo);

        return true;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- MENTORIA EN VIVO ---");
        super.mostrarInformacion();
        System.out.println("Enlace: " + enlaceVideollamada);
        System.out.println("Cupo maximo: " + cupoMaximo);
        System.out.println("Alumnos inscritos: " + alumnosInscritos);
    }
}
